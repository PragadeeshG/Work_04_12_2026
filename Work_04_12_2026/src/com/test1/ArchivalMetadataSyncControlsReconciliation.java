package com.test1;

public class ArchivalMetadataSyncControlsReconciliation {
	private long metadataReconciliationId;
	private long metadataSyncControlId;
	private long metadataSyncExecutionId;
	private String reconciliationJobId;
	private String sourceRepositoryId;
	private String targetRepositoryId;
	private String reconciliationType;
	private String reconciliationStrategy;
	private long sourceMetadataRecordCount;
	private long targetMetadataRecordCount;
	private long matchedMetadataRecordCount;
	private long unmatchedMetadataRecordCount;
	private long missingMetadataRecordCount;
	private long duplicateMetadataRecordCount;
	private long inconsistentAttributeCount;
	private long reconciledRecordCount;
	private long failedReconciliationCount;
	private String metadataConsistencyScore;

	public ArchivalMetadataSyncControlsReconciliation() {

	}

	public ArchivalMetadataSyncControlsReconciliation(long metadataReconciliationId, long metadataSyncControlId,
			long metadataSyncExecutionId, String reconciliationJobId, String sourceRepositoryId,
			String targetRepositoryId, String reconciliationType, String reconciliationStrategy,
			long sourceMetadataRecordCount, long targetMetadataRecordCount, long matchedMetadataRecordCount,
			long unmatchedMetadataRecordCount, long missingMetadataRecordCount, long duplicateMetadataRecordCount,
			long inconsistentAttributeCount, long reconciledRecordCount, long failedReconciliationCount,
			String metadataConsistencyScore) {
		super();
		this.metadataReconciliationId = metadataReconciliationId;
		this.metadataSyncControlId = metadataSyncControlId;
		this.metadataSyncExecutionId = metadataSyncExecutionId;
		this.reconciliationJobId = reconciliationJobId;
		this.sourceRepositoryId = sourceRepositoryId;
		this.targetRepositoryId = targetRepositoryId;
		this.reconciliationType = reconciliationType;
		this.reconciliationStrategy = reconciliationStrategy;
		this.sourceMetadataRecordCount = sourceMetadataRecordCount;
		this.targetMetadataRecordCount = targetMetadataRecordCount;
		this.matchedMetadataRecordCount = matchedMetadataRecordCount;
		this.unmatchedMetadataRecordCount = unmatchedMetadataRecordCount;
		this.missingMetadataRecordCount = missingMetadataRecordCount;
		this.duplicateMetadataRecordCount = duplicateMetadataRecordCount;
		this.inconsistentAttributeCount = inconsistentAttributeCount;
		this.reconciledRecordCount = reconciledRecordCount;
		this.failedReconciliationCount = failedReconciliationCount;
		this.metadataConsistencyScore = metadataConsistencyScore;
	}

	public long getMetadataReconciliationId() {
		return metadataReconciliationId;
	}

	public void setMetadataReconciliationId(long metadataReconciliationId) {
		this.metadataReconciliationId = metadataReconciliationId;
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

	public String getReconciliationJobId() {
		return reconciliationJobId;
	}

	public void setReconciliationJobId(String reconciliationJobId) {
		this.reconciliationJobId = reconciliationJobId;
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

	public String getReconciliationType() {
		return reconciliationType;
	}

	public void setReconciliationType(String reconciliationType) {
		this.reconciliationType = reconciliationType;
	}

	public String getReconciliationStrategy() {
		return reconciliationStrategy;
	}

	public void setReconciliationStrategy(String reconciliationStrategy) {
		this.reconciliationStrategy = reconciliationStrategy;
	}

	public long getSourceMetadataRecordCount() {
		return sourceMetadataRecordCount;
	}

	public void setSourceMetadataRecordCount(long sourceMetadataRecordCount) {
		this.sourceMetadataRecordCount = sourceMetadataRecordCount;
	}

	public long getTargetMetadataRecordCount() {
		return targetMetadataRecordCount;
	}

	public void setTargetMetadataRecordCount(long targetMetadataRecordCount) {
		this.targetMetadataRecordCount = targetMetadataRecordCount;
	}

	public long getMatchedMetadataRecordCount() {
		return matchedMetadataRecordCount;
	}

	public void setMatchedMetadataRecordCount(long matchedMetadataRecordCount) {
		this.matchedMetadataRecordCount = matchedMetadataRecordCount;
	}

	public long getUnmatchedMetadataRecordCount() {
		return unmatchedMetadataRecordCount;
	}

	public void setUnmatchedMetadataRecordCount(long unmatchedMetadataRecordCount) {
		this.unmatchedMetadataRecordCount = unmatchedMetadataRecordCount;
	}

	public long getMissingMetadataRecordCount() {
		return missingMetadataRecordCount;
	}

	public void setMissingMetadataRecordCount(long missingMetadataRecordCount) {
		this.missingMetadataRecordCount = missingMetadataRecordCount;
	}

	public long getDuplicateMetadataRecordCount() {
		return duplicateMetadataRecordCount;
	}

	public void setDuplicateMetadataRecordCount(long duplicateMetadataRecordCount) {
		this.duplicateMetadataRecordCount = duplicateMetadataRecordCount;
	}

	public long getInconsistentAttributeCount() {
		return inconsistentAttributeCount;
	}

	public void setInconsistentAttributeCount(long inconsistentAttributeCount) {
		this.inconsistentAttributeCount = inconsistentAttributeCount;
	}

	public long getReconciledRecordCount() {
		return reconciledRecordCount;
	}

	public void setReconciledRecordCount(long reconciledRecordCount) {
		this.reconciledRecordCount = reconciledRecordCount;
	}

	public long getFailedReconciliationCount() {
		return failedReconciliationCount;
	}

	public void setFailedReconciliationCount(long failedReconciliationCount) {
		this.failedReconciliationCount = failedReconciliationCount;
	}

	public String getMetadataConsistencyScore() {
		return metadataConsistencyScore;
	}

	public void setMetadataConsistencyScore(String metadataConsistencyScore) {
		this.metadataConsistencyScore = metadataConsistencyScore;
	}

}
