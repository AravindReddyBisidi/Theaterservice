package com.alpha.theaterservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class UpdateMovieDto {
	
	@NotBlank(message = "Existing movie title is required")
    private String title;

    @NotBlank(message = "New movie title is required")
    private String newtitle;

    @NotBlank(message = "Movie description is required")
    private String description;

    @NotBlank(message = "Movie cast is required")
    private String caste;

    @NotNull(message = "Movie duration is required")
    @Positive(message = "Movie duration must be greater than zero")
    private Double duration;

    @NotBlank(message = "Movie language is required")
    private String language;
		public UpdateMovieDto( String title, String description, String caste, Double duration,
				String language,String newtitle) {
			super();
			
			this.title = title;
			this.newtitle=newtitle;
			this.description = description;
			this.caste = caste;
			this.duration = duration;
			this.language = language;
		}
		public String getNewtitle() {
			return newtitle;
		}
		public void setNewtitle(String newtitle) {
			this.newtitle = newtitle;
		}
		public UpdateMovieDto() {
			super();
		}
		
		
		public String getTitle() {
			return title;
		}
		public void setTitle(String title) {
			this.title = title;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public String getCaste() {
			return caste;
		}
		public void setCaste(String caste) {
			this.caste = caste;
		}
		public Double getDuration() {
			return duration;
		}
		public void setDuration(Double duration) {
			this.duration = duration;
		}
		public String getLanguage() {
			return language;
		}
		public void setLanguage(String language) {
			this.language = language;
		}
	    
	    
}
