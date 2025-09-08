package com.board.jsp.service;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import com.board.jsp.dao.BoardDao;
import com.board.jsp.dao.UserDao;
import com.board.jsp.view.BoardDetailView;
import com.board.jsp.view.BoardListView;
import com.board.jsp.view.CommentListView;
import com.board.jsp.vo.User;

public class UserService {
	
	// Cipher 가 사용할 알고리즘, 모드, 패딩
	private static final String TRANSFORMATION = "AES/GCM/NoPadding";
	// iv(초기화 벡터, 랜덤 seed 같은 느낌) 매번 다른 값으로 암호화되게 한다. 의 길이
	private static final int IV_LEN = 12;
	// 기밀성 + 무결성 을 위해 암호문에 붙는 태그 의 길이
	private static final int TAG_BITS = 128;
	
	// 회원가입 
	public int registUser(String userLoginId, String userLoginPwd, String userName) {
		
		String key = "";
		
		try {
			InitialContext ctx = new InitialContext();
			key = (String) ctx.lookup("java:comp/env/crypto/AesKey");
		} catch (NamingException e) {
			e.printStackTrace();
		}
		
		String encryptedPwd = "";
		
		try {
			encryptedPwd = encryptBase64(key, userLoginPwd.getBytes("UTF-8"));
			
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		UserDao userDao = new UserDao();
		
		int result = userDao.registUser(userLoginId, encryptedPwd, userName);
		
		return result;
	}

	// 암호화
	public static String encryptBase64(String base64Key, byte[] plaintext) throws Exception {
		byte[] key = Base64.getDecoder().decode(base64Key);
		byte[] iv = new byte[IV_LEN];
		new SecureRandom().nextBytes(iv);

		Cipher cipher = Cipher.getInstance(TRANSFORMATION);
		cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(key, "AES"), new GCMParameterSpec(TAG_BITS, iv));

		byte[] ct = cipher.doFinal(plaintext);

		byte[] out = new byte[iv.length + ct.length];
		System.arraycopy(iv, 0, out, 0, iv.length);
		System.arraycopy(ct, 0, out, iv.length, ct.length);

		return Base64.getEncoder().encodeToString(out);
	}
	
	// 로그인
	public boolean login(String userLoginId, String userLoginPwd) {
		
		boolean loginOk = false;
		
		UserDao userDao = new UserDao();
		
		// 아이디 검색된 갯수
		int idCount = userDao.idCount(userLoginId);
		
		if (idCount == 0) {
			
			return false;
		}
		
		
		String encryptedPwd = userDao.getEncryptedPwd(userLoginId);
		
	    if (encryptedPwd == null) {
	    	return false;
	    }
		
		String key = "";
		
		try {
			InitialContext ctx = new InitialContext();
			key = (String) ctx.lookup("java:comp/env/crypto/AesKey");
		} catch (NamingException e) {
			e.printStackTrace();
		}
		
		String originPwd = "";
		
		try {
			byte[] plain = decryptBase64(key, encryptedPwd);
			originPwd = new String(plain, StandardCharsets.UTF_8);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		if (originPwd != null && !originPwd.equals("") && userLoginPwd != null && !userLoginPwd.equals("")) {
			
			if (originPwd.equals(userLoginPwd)) {
				
				loginOk = true;
			}
		}
	    
	    return loginOk;
	}
	
	// 복호화
	public static byte[] decryptBase64(String base64Key, String base64IvCt) throws Exception {
		byte[] key = Base64.getDecoder().decode(base64Key);
		byte[] ivct = Base64.getDecoder().decode(base64IvCt);

		byte[] iv = Arrays.copyOfRange(ivct, 0, IV_LEN);
		byte[] ct = Arrays.copyOfRange(ivct, IV_LEN, ivct.length);

		Cipher cipher = Cipher.getInstance(TRANSFORMATION);
		cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(key, "AES"), new GCMParameterSpec(TAG_BITS, iv));

		return cipher.doFinal(ct); // 위·변조 시 AEADBadTagException 발생
	}
	
	// 유저아이디 (번호) 얻기
	public int getUserId(String userLoginId) {
		
		UserDao userDao = new UserDao();
		
		int userId = userDao.getUserId(userLoginId);
		
		return userId;
	}
	
	
	
}