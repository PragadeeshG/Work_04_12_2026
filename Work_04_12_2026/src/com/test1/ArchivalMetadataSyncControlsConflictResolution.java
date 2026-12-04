package com.test1;

public class ArchivalMetadataSyncControlsConflictResolution {
	private long conflictResolutionId;
	private long metadataSyncControlId;
	private long metadataSyncExecutionId;
	private String recordId;
	private String recordName;
	private String sourceRepositoryId;
	private String targetRepositoryId;
	private String metadataAttributeName;
	private String sourceMetadataValue;
	private String targetMetadataValue;
	private String sourceMetadataVersion;
	private String targetMetadataVersion;
	private String conflictType;
	private String conflictSeverity;
	private String conflictDetectionTime;
	private String conflictResolutionStrategy;
	private String authoritativeRepository;
	private String resolvedMetadataValue;

	public ArchivalMetadataSyncControlsConflictResolution() {

	}

	public ArchivalMetadataSyncControlsConflictResolution(long conflictResolutionId, long metadataSyncControlId,
			long metadataSyncExecutionId, String recordId, String recordName, String sourceRepositoryId,
			String targetRepositoryId, String metadataAttributeName, String sourceMetadataValue,
			String targetMetadataValue, String sourceMetadataVersion, String targetMetadataVersion, String conflictType,
			String conflictSeverity, String conflictDetectionTime, String conflictResolutionStrategy,
			String authoritativeRepository, String resolvedMetadataValue) {
		super();
		this.conflictResolutionId = conflictResolutionId;
		this.metadataSyncControlId = metadataSyncControlId;
		this.metadataSyncExecutionId = metadataSyncExecutionId;
		this.recordId = recordId;
		this.recordName = recordName;
		this.sourceRepositoryId = sourceRepositoryId;
		this.targetRepositoryId = targetRepositoryId;
		this.metadataAttributeName = metadataAttributeName;
		this.sourceMetadataValue = sourceMetadataValue;
		this.targetMetadataValue = targetMetadataValue;
		this.sourceMetadataVersion = sourceMetadataVersion;
		this.targetMetadataVersion = targetMetadataVersion;
		this.conflictType = conflictType;
		this.conflictSeverity = conflictSeverity;
		this.conflictDetectionTime = conflictDetectionTime;
		this.conflictResolutionStrategy = conflictResolutionStrategy;
		this.authoritativeRepository = authoritativeRepository;
		this.resolvedMetadataValue = resolvedMetadataValue;
	}

	public long getConflictResolutionId() {
		return conflictResolutionId;
	}

	public void setConflictResolutionId(long conflictResolutionId) {
		this.conflictResolutionId = conflictResolutionId;
	}

	public long getMetadataSyncControlId() {
		return metadataSyncControlId;
	}

	public void setMetadataSyncControlId(long metadataSyncControlId) {
		this.metadataSyncControlId = metadataSyncControlId;
	}

	public long getMetadataSyncExecutionId() {
		return metadataSyncExecutionId;
	}

	public void setMetadataSyncExecutionId(long metadataSyncExecutionId) {
		this.metadataSyncExecutionId = metadataSyncExecutionId;
	}

	public String getRecordId() {
		return recordId;
	}

	public void setRecordId(String recordId) {
		this.recordId = recordId;
	}

	public String getRecordName() {
		return recordName;
	}

	public void setRecordName(String recordName) {
		this.recordName = recordName;
	}

	public String getSourceRepositoryId() {
		return sourceRepositoryId;
	}

	public void setSourceRepositoryId(String sourceRepositoryId) {
		this.sourceRepositoryId = sourceRepositoryId;
	}

	public String getTargetRepositoryId() {
		return targetRepositoryId;
	}

	public void setTargetRepositoryId(String targetRepositoryId) {
		this.targetRepositoryId = targetRepositoryId;
	}

	public String getMetadataAttributeName() {
		return metadataAttributeName;
	}

	public void setMetadataAttributeName(String metadataAttributeName) {
		this.metadataAttributeName = metadataAttributeName;
	}

	public String getSourceMetadataValue() {
		return sourceMetadataValue;
	}

	public void setSourceMetadataValue(String sourceMetadataValue) {
		this.sourceMetadataValue = sourceMetadataValue;
	}

	public String getTargetMetadataValue() {
		return targetMetadataValue;
	}

	public void setTargetMetadataValue(String targetMetadataValue) {
		this.targetMetadataValue = targetMetadataValue;
	}

	public String getSourceMetadataVersion() {
		return sourceMetadataVersion;
	}

	public void setSourceMetadataVersion(String sourceMetadataVersion) {
		this.sourceMetadataVersion = sourceMetadataVersion;
	}

	public String getTargetMetadataVersion() {
		return targetMetadataVersion;
	}

	public void setTargetMetadataVersion(String targetMetadataVersion) {
		this.targetMetadataVersion = targetMetadataVersion;
	}

	public String getConflictType() {
		return conflictType;
	}

	public void setConflictType(String conflictType) {
		this.conflictType = conflictType;
	}

	public String getConflictSeverity() {
		return conflictSeverity;
	}

	public void setConflictSeverity(String conflictSeverity) {
		this.conflictSeverity = conflictSeverity;
	}

	public String getConflictDetectionTime() {
		return conflictDetectionTime;
	}

	public void setConflictDetectionTime(String conflictDetectionTime) {
		this.conflictDetectionTime = conflictDetectionTime;
	}

	public String getConflictResolutionStrategy() {
		return conflictResolutionStrategy;
	}

	public void setConflictResolutionStrategy(String conflictResolutionStrategy) {
		this.conflictResolutionStrategy = conflictResolutionStrategy;
	}

	public String getAuthoritativeRepository() {
		return authoritativeRepository;
	}

	public void setAuthoritativeRepository(String authoritativeRepository) {
		this.authoritativeRepository = authoritativeRepository;
	}

	public String getResolvedMetadataValue() {
		return resolvedMetadataValue;
	}

	public void setResolvedMetadataValue(String resolvedMetadataValue) {
		this.resolvedMetadataValue = resolvedMetadataValue;
	}

}
