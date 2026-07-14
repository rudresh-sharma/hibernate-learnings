package com.tut.ProjectWithMaven;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Answer {
	
	@Id
	@Column(name="answer_id")
	private int answerId;
	
	@Column(name="answer")
	private String answer;
	
//	@OneToOne(mappedBy = "answer")
//	private Questions question;
	
	@ManyToOne
	@JoinColumn(name = "question_id")
	private Questions question;
	
	
	
	public Answer() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public Answer(int answerId, String answer, Questions question) {
		super();
		this.answerId = answerId;
		this.answer = answer;
		this.question = question;
	}


	public int getAnswerId() {
		return answerId;
	}

	public void setAnswerId(int answerId) {
		this.answerId = answerId;
	}

	public String getAnswer() {
		return answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}
	
	
	public Questions getQuestion() {
		return question;
	}

	public void setQuestion(Questions question) {
		this.question = question;
	}

	@Override
	public String toString() {
		return "Answer [answerId=" + answerId + ", answer=" + answer + "]";
	}
	
	
	
}
