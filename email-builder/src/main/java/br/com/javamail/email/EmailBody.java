package br.com.javamail.email;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.stringtemplate.v4.ST;

import br.com.javamail.email.builder.EmailBodyBuilder;

/**
 * The body of an email.
 */
public final class EmailBody {
	private final String content;
	private final String type;
	private final String encode;
	private final List<File> files;

	/**
	 * Initializes a new instance of the EmailBody class.
	 * 
	 * @param builder
	 *           The builder.
	 */
	protected EmailBody(Builder builder) {
		this.content = builder.content;
		this.type = builder.type;
		this.files = builder.files;
		this.encode = builder.encode;
	}

	/**
	 * Gets a default builder instance.
	 * 
	 * @return A default builder.
	 */
	public static EmailBodyBuilder builder() {
		return new EmailBody.Builder();
	}

	/**
	 * Creates an email body from the target string.
	 * 
	 * @param body
	 *           The string.
	 * @return An email body.
	 */
	public static EmailBody fromString(String body) {
		return builder().content(body).build();
	}

	/**
	 * Gets the content.
	 * 
	 * @return The content.
	 */
	public String getContent() {
		return this.content;
	}

	/**
	 * Gets the type.
	 * 
	 * @return The type.
	 */
	public String getType() {
		return this.type;
	}

	/**
	 * @return the files
	 */
	public List<File> getFiles() {
		return files;
	}
	
	public String getEncode() {
		return this.encode;
	}

	/**
	 * Handles building EmailBody objects.
	 */
	public static class Builder implements EmailBodyBuilder {
		private String content;
		private String type;
		private String encode;

		private Map<String, Object> replacements;
		private Character delimiter;
		private List<File> files;

		/**
		 * Initializes a new instance of the Builder class.
		 */
		public Builder() {
			this.replacements = new HashMap<String, Object>();
			this.type = "text/html";
		}

		@Override
		public EmailBodyBuilder content(String body) {
			this.content = body;
			return this;
		}

		@Override
		public EmailBodyBuilder type(String type) {
			this.type = type;
			return this;
		}

		@Override
		public EmailBodyBuilder replace(String tag, Object content) {
			this.replacements.put(tag, content);
			return this;
		}

		@Override
		public EmailBodyBuilder delimiter(char delimiter) {
			this.delimiter = delimiter;
			return this;
		}

		@Override
		public EmailBody build() {
			if (StringUtils.isNotBlank(this.content) && this.replacements.size() != 0) {
				// Use StringTemplate for replacements.
				ST template = this.delimiter == null ? new ST(this.content) : new ST(this.content, this.delimiter, this.delimiter);

				for (Entry<String, Object> entry : this.replacements.entrySet()) {
					template.add(entry.getKey(), entry.getValue());
				}
				this.content = template.render();
			}
			return new EmailBody(this);
		}

		@Override
		public EmailBodyBuilder attachments(List<File> files) {
			this.files = files;
			return this;
		}

		@Override
		public EmailBodyBuilder content(String arquivo, String encode, String type) throws IOException {
			content = FileUtils.readFileToString(new File(arquivo));
			this.type = type;
			this.encode = encode;
			return this;
		}

		public String getEncode() {
			return encode;
		}

		public void setEncode(String encode) {
			this.encode = encode;
		}
	}

	
}
