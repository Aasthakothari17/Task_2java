package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class LoanDTO {
	@Id
	private int id;
	private long memberId;
	private long bookId;
	public LoanDTO() {
	
	}
	public LoanDTO(int id, long memberId, long bookId) {
		this.id = id;
		this.memberId = memberId;
		this.bookId = bookId;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public long getMemberId() {
		return memberId;
	}
	public void setMemberId(long memberId) {
		this.memberId = memberId;
	}
	public long getBookId() {
		return bookId;
	}
	public void setBookId(long bookId) {
		this.bookId = bookId;
	}
	@Override
	public String toString() {
		return "LoanDTO [id=" + id + ", memberId=" + memberId + ", bookId=" + bookId + "]";
	}
	
	

}
