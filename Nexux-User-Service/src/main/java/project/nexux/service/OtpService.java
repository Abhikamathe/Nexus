package project.nexux.service;

import java.security.SecureRandom;
import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class OtpService {
	
	@Autowired
	StringRedisTemplate redisTemplate;
	
	public String generateOtp(String userName) {
		
		SecureRandom random = new SecureRandom();
		int otpInt = random.nextInt(100000);
		String otp = String.format("%06d", otpInt);
		
		String key = "user:"+userName;
		redisTemplate.opsForValue().set(key,otp,Duration.ofMinutes(5));
		System.out.println(otp);
		
		return otp;
	}
	
	
}
