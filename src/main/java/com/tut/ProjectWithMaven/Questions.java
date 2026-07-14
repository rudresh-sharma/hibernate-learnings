package com.tut.ProjectWithMaven;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Questions {
	
	@Id
	@Column(name="question_id")
	private int questionId;
	
	@Column(name="question")
	private String question;
	
//	@OneToOne
//	@JoinColumn(name = "a_id")
//	private Answer answer;
	
	@OneToMany(mappedBy = "question", cascade = jakarta.persistence.CascadeType.ALL)
	private List<Answer> answer;
	
	
	
	public List<Answer> getAnswer() {
		return answer;
	}

	public Questions(int questionId, String question, List<Answer> answer) {
	super();
	this.questionId = questionId;
	this.question = question;
	this.answer = answer;
}

	public Questions() {
		super();
		// TODO Auto-generated constructor stub
	}

	public void setAnswer(List<Answer> answer) {
		this.answer = answer;
	}

	public int getQuestionId() {
		return questionId;
	}

	public void setQuestionId(int questionId) {
		this.questionId = questionId;
	}

	public String getQuestion() {
		return question;
	}

	public void setQuestion(String question) {
		this.question = question;
	}
	

	

	@Override
	public String toString() {
		return "Questions [questionId=" + questionId + ", question=" + question + "]";
	}
	
	
	
}
