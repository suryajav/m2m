package com.m2m.dto;

import jakarta.validation.constraints.NotBlank;

public class CourseDTO {
	
	
	  private Long id;

	    @NotBlank(message = "Title required")
	    private String title;

	    public CourseDTO() {
			super();
			// TODO Auto-generated constructor stub
		}

		public CourseDTO(Long id, @NotBlank(message = "Title required") String title, String description) {
			super();
			this.id = id;
			this.title = title;
			this.description = description;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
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

		private String description;
	
	
	

}
