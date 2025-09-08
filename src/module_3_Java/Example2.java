package module_3_Java;

public class Example2 {

	public static void main(String[] args) {
}
	
	private static final long 
	private ClientRep Submitter;
	private String getSignInClientNAS;
	private String FileContainer;
	private List<FileInformation> getUploadFileList;
	private List<String> FileDescription;
	private SendFile = sendFile;
	
	private String FormKinds = "";
	
	
	
	public SendFilePackageResult() {
		
	}
	
	
	
	
	@override
	public SendFileResponse sendFileRequest( SendFilePackageResult sendFilePackageResult) {
		log.degub("sendFileRequest in Example2");
		
		SendFileRequest sfr = new SendFileRequest();
		FileContainer currentFileContainer = getFilecontainerById(sendFilePackageResult.getFileContainerId());
		String fileStoreId = "";
		
		SendFile SF = sendFilePackageResult.getSendFile();
		SF.setfc(currentFileContainer);
		
		Boolean isBAC = currentFileContainer.isBAC();
		
		if(sendFilePackageResult.getFormKinds() != null) {
			if (!sendFilePackageResult.getFormKinds().isEmpty) {
				if (currentFileContainer.getFcId().equals("BACH_1_RES") || currentFileContainer.getFcId().equals("BACH_1_MET")) {
					fileStoreId = WuForms.codeToDB(sendFilePackageResult.getFormKinds());
				} else if (currentFileContainer.getFcId().equals("BACH_1_BIT") || currentFileContainer.getFcId().equals("BACH_1_WAP")) {
					fileStoreId = WuDocs.codeToDB(sendFilePackageResult.getFormKinds());
				}
			}
 		}
		
		if (fileStoreId.isEmpty()) {
			fileStoreId = currentFileContainer.getFileStoreId();
		}
		
		log.info("STM client NAS: " + SendFilePackageResult.getSignInClientNAS());
		
		if (SF.getClient() == null) {
			log.info("SF client is null");
		} else {
			log info("SF client:" + SF.getClient.toString());
		}
		
		return sfr.SendFile(SendFilePackageResult.getSubmitter(), isBAC, SendFilePackageResult.getUploadFileList(), SF, 
				SendFilePackageResult.getSignInClientNAS(), SendFilePackageResult.getFileStoreId(), fileStoreId);
	}

}

