package com.day12.springCore;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class NotificationService {
	private List<String> notificationTypeService;
	
	private Set<String> serviceRegions;
	
	private Map<String, String> notificationProvider;
	
	private Properties basicConfProperties;

	public List<String> getNotificationTypeService() {
		return notificationTypeService;
	}

	public void setNotificationTypeService(List<String> notificationTypeService) {
		this.notificationTypeService = notificationTypeService;
	}

	public Set<String> getServiceRegions() {
		return serviceRegions;
	}

	public void setServiceRegions(Set<String> serviceRegions) {
		this.serviceRegions = serviceRegions;
	}

	public Map<String, String> getNotificationProvider() {
		return notificationProvider;
	}

	public void setNotificationProvider(Map<String, String> notificationProvider) {
		this.notificationProvider = notificationProvider;
	}

	public Properties getBasicConfProperties() {
		return basicConfProperties;
	}

	public void setBasicConfProperties(Properties basicConfProperties) {
		this.basicConfProperties = basicConfProperties;
	}

	@Override
	public String toString() {
		return "NotificationService [notificationTypeService=" + notificationTypeService + ", serviceRegions="
				+ serviceRegions + ", notificationProvider=" + notificationProvider + ", basicConfProperties="
				+ basicConfProperties + "]";
	}
	
	

	}
