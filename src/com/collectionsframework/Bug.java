package com.collectionsframework;

public class Bug {

	int bugId;
	String bugName;
	String Priority;

	public Bug(int bugId, String bugName, String Priority) {
		super();
		this.bugId = bugId;
		this.bugName = bugName;
		this.Priority = Priority;
	}

	public int getBugId() {
		return bugId;
	}

	public void setBugId(int bugId) {
		this.bugId = bugId;
	}

	public String getBugName() {
		return bugName;
	}

	public void setBugName(String bugName) {
		this.bugName = bugName;
	}

	public String getPriority() {
		return Priority;
	}

	public void setPriority(String priority) {
		Priority = priority;
	}

	@Override
	public String toString() {
		return "Bug [bugId=" + bugId + ", bugName=" + bugName + ", Priority=" + Priority + "]";
	}

}
