package br.com.javamail.email;

import java.io.File;
import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author Indra
 *
 */
public class Attachment {

	private List<File> filesFile;
	private Map<String, byte[]> filesByte;

	public List<File> getFilesFile() {
		return filesFile;
	}

	public void setFilesFile(List<File> filesFile) {
		this.filesFile = filesFile;
	}

	public Map<String, byte[]> getFilesByte() {
		return filesByte;
	}

	public void setFilesByte(Map<String, byte[]> filesByte) {
		this.filesByte = filesByte;
	}

}
