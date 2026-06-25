package com.xencio.nextbankapi.sdk.v1.util;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.HexUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.asymmetric.KeyType;
import cn.hutool.crypto.asymmetric.SM2;
import cn.hutool.crypto.symmetric.SM4;
import cn.hutool.crypto.symmetric.SymmetricCrypto;
import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v1.exception.ApiException;

import java.util.HashMap;
import java.util.Map;

import static cn.hutool.crypto.Mode.ECB;
import static cn.hutool.crypto.Padding.PKCS5Padding;

public class NextBankSmUtil {
    /**
     * 封装加密请求参数的方法
     * @param xencioPublicKey XENCIO公钥
     * @param userPrivateKey 用户私钥
     * @param businessData 业务数据JSON字符串
     * @return 包含加密参数的Map
     */
    public static Map<String, String> prepareEncryptedRequestParams(String xencioPublicKey, String userPrivateKey, String businessData) {
        Map<String, String> result = new HashMap<>();
        // 1. 生成SM4密钥
        String sm4Key = generateSm4Key();

        // 2. 用XENCIO公钥加密SM4密钥
        String encryptedSm4Key = encryptSm4Key(xencioPublicKey, sm4Key);
        result.put("xencio-key", encryptedSm4Key);

        // 3. 使用用户私钥对业务数据进行签名
        String signature = sign(userPrivateKey, businessData);
        result.put("sign", signature);

        // 4. 使用SM4密钥加密业务数据
        String encryptedData = encrpytRequestData(businessData, sm4Key);
        result.put("reqData", encryptedData);

        return result;
    }
    
    /**
     * 封装解密和验签响应数据的方法
     * @param xencioPublicKey XENCIO公钥
     * @param userPrivateKey 用户私钥
     * @param encryptedSm4Key 加密的SM4密钥
     * @param signature 响应数据签名
     * @param encryptedData 加密的响应数据
     * @return 解密和验签后的结果Map，包含解密后的数据和验签结果
     */
    public static JsonObject decryptAndVerifyResponse(String xencioPublicKey, String userPrivateKey,
                                                      String encryptedSm4Key, String signature, String encryptedData) throws ApiException {
        try {
            // 1. 使用用户私钥解密SM4密钥
            String sm4Key = decryptSm4Key(userPrivateKey, encryptedSm4Key);
            
            // 2. 使用SM4密钥解密响应数据
            String decryptedData = decrpytResponseData(encryptedData, sm4Key);
            
            // 3. 使用XENCIO公钥验证签名
            boolean verifyResult = verifySign(decryptedData, signature, xencioPublicKey);
            if(verifyResult){
                return GsonUtil.fromJsonToJsonObject(decryptedData);
            }
            else{
                throw new ApiException("API解密签名验证失败");
            }
        } catch (Exception e) {
            throw new ApiException("API解密签名验证失败");
        }
    }




    public static String encrpytRequestData(String jsonBody,String sm4Key){
        SymmetricCrypto sm4 = new SM4(ECB, PKCS5Padding, sm4Key.getBytes(CharsetUtil.CHARSET_UTF_8));
        byte[] encrypHex = sm4.encrypt(jsonBody);
        return Base64.encode(encrypHex);
    }

    public static String decrpytResponseData(String responseDataEncrypt,String sm4Key){
        SymmetricCrypto sm4 = new SM4(ECB, PKCS5Padding, sm4Key.getBytes(CharsetUtil.CHARSET_UTF_8));
        return sm4.decryptStr(responseDataEncrypt);
    }

    public static String sign(String userPrivateKey,String jsonBody){
        SM2 sm2Pri = SmUtil.sm2(userPrivateKey, null);
        return HexUtil.encodeHexStr(sm2Pri.sign(jsonBody.getBytes(CharsetUtil.CHARSET_UTF_8)));
    }

    public static String encryptSm4Key(String xencioPublicKey,String sm4Key){
        SM2 sm2Pub = SmUtil.sm2(null, xencioPublicKey);
        return sm2Pub.encryptBase64(sm4Key, KeyType.PublicKey);
    }

    public static String decryptSm4Key(String userPrivateKey,String encryptSm4Key){
        // 1.非对称解密：SM2,用私钥解密，得到 SM4密钥
        SM2 sm2 = SmUtil.sm2(userPrivateKey, null);
        return StrUtil.utf8Str(sm2.decrypt(encryptSm4Key, KeyType.PrivateKey));
    }

    public static String generateSm4Key(){
        return RandomUtil.randomString(16);
    }

    public static boolean verifySign(String jsonBody,String sign,String xencioPublicKey){
        SM2 sm2Pub = SmUtil.sm2(null, xencioPublicKey);
        return sm2Pub.verify(jsonBody.getBytes(CharsetUtil.CHARSET_UTF_8), HexUtil.decodeHex(sign));
    }
}