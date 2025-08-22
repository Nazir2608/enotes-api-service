package com.nazir.enotes.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.nazir.enotes.dto.FavouriteNoteDto;
import com.nazir.enotes.dto.NotesDto;
import com.nazir.enotes.dto.NotesResponse;
import com.nazir.enotes.entity.FileDetails;

public interface NotesService {

	public Boolean saveNotes(String notes, MultipartFile file) throws Exception;

	public List<NotesDto> getAllNotes();

	public byte[] downloadFile(FileDetails fileDtls) throws Exception;

	public FileDetails getFileDetails(Integer id) throws Exception;

	public NotesResponse getAllNotesByUser(Integer pageNo, Integer pageSize);

	public NotesResponse getNotesByUserSearch(Integer pageNo, Integer pageSize,String keyword);
	
	public void softDeleteNotes(Integer id) throws Exception;

	public void restoreNotes(Integer id) throws Exception;

	public List<NotesDto> getUserRecycleBinNotes();

	public void hardDeleteNotes(Integer id) throws Exception;

	public void emptyRecycleBin();

	public void favoriteNotes(Integer noteId) throws Exception;

	public void unFavoriteNotes(Integer noteId) throws Exception;

	public List<FavouriteNoteDto> getUserFavoriteNotes() throws Exception;

	public Boolean copyNotes(Integer id) throws Exception;

}
