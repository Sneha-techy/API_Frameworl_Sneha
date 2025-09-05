package com.ninza.hrm.api.pojpclasses;

public class ProjectPOjo {

private String projectName;
private String createdBy;
private int teamSize;
private String status;
public ProjectPOjo() {}

public ProjectPOjo(String projectName, String createdBy, int teamSize, String status) {
	
	this.projectName = projectName;
	this.createdBy = createdBy;
	this.teamSize = teamSize;
	this.status = status;
}
public String getProjectName() {
	return projectName;
}
public void setProjectName(String projectName) {
	this.projectName = projectName;
}
public String getCreatedBy() {
	return createdBy;
}
public void setCreatedBy(String createdBy) {
	this.createdBy = createdBy;
}
public int getTeamSize() {
	return teamSize;
}
public void setTeamSize(int teamSize) {
	this.teamSize = teamSize;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}

}