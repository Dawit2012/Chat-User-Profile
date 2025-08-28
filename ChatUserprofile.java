package name.common;

import java.io.Serializable;

public class ChatUserProfile implements Serializable{
	
	private static final long serialVersionUID = 1L;
	private String userIP;
	private String userName;
	
	
	public ChatUserProfile (String name, String ip){
		userIP = ip;
		userName = name;
	}


	public String getUserIP() {
		return userIP;
	}


	public String getUserName() {
		return userName;
	}
	
	
	/**