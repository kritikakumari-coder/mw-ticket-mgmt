
package com.finnomo.mw.utility;

import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.annotation.PostConstruct;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.finnomo.mw.constants.ApplicationConstants;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class One97PayWalletWebEncription {

	private static Cipher cipher;
	private static SecretKeySpec skeySpec;
	private static IvParameterSpec iv;
	@Value("${bo.key}")
	private String key;
	@Value("${bo.initVector}")
	private String initVector;
	@PostConstruct
	public void setup() {
		String mainKey = null;
		try {
			mainKey = mD5(key);
			if (mainKey == null)
				throw new NullPointerException("Main Key is null");
			// Secret key object
			skeySpec = new SecretKeySpec(mainKey.getBytes(StandardCharsets.UTF_8), "AES");

			iv = new IvParameterSpec(initVector.getBytes(StandardCharsets.UTF_8));

			cipher = Cipher.getInstance(ApplicationConstants.AES_CBC_PKCS5PADDING);
			

		} catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
			log.error("Error in initialization {}", e.getMessage());
		} catch (Exception e) {
			log.error("Error in initialization ,{}", e.getMessage());
		}
	}

	public static String encrypt(String value) {
		try {
			cipher.init(Cipher.ENCRYPT_MODE, skeySpec, iv);
			byte[] encrypted = cipher.doFinal(value.getBytes());
			return Base64.getEncoder().encodeToString(encrypted);
		} catch (Exception ex) {
			log.error("error occured encrypt: msg:{}", ex.getMessage());
		}
		return null;
	}

	public static String decrypt(String encrypted) {
		try {
			cipher.init(Cipher.DECRYPT_MODE, skeySpec, iv);
			byte[] original = cipher.doFinal(Base64.getDecoder().decode(encrypted));
			return new String(original);
		} catch (Exception ex) {
			log.error("error occured in decrypt : msg:{}", ex.getMessage());
		}
		return null;
	}
	public static String mD5(String md5) {
		try {
			java.security.MessageDigest md = DigestUtils.getMd5Digest();
			byte[] array = md.digest(md5.getBytes(StandardCharsets.UTF_8));
			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < array.length; ++i) {
				sb.append(Integer.toHexString((array[i] & 0xFF) | 0x100).substring(1, 3));
			}
			return sb.toString();
		} catch (Exception e) {
			log.error("error occured in MD5: msg:{}", e.getMessage());
		}
		return null;
	}
	private One97PayWalletWebEncription() {}
	
}
