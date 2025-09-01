package com.dineease.dto;

public class ReserveDto {
	
	Long userId;
	Long tableId;
	Integer numOfGuests;
	String specialRequests;
	String status;
	String startTime;
	String endTime;
	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getTableId() {
		return tableId;
	}
	public void setTableId(Long tableId) {
		this.tableId = tableId;
	}
	public Integer getNumOfGuests() {
		return numOfGuests;
	}
	public void setNumOfGuests(Integer numOfGuests) {
		this.numOfGuests = numOfGuests;
	}
	public String getSpecialRequests() {
		return specialRequests;
	}
	public void setSpecialRequests(String specialRequets) {
		this.specialRequests = specialRequets;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
}
