package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Note;
import com.example.demo.service.NoteService;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "http://frontend-notes-pgnb.vercel.app")
public class NoteController {
	
	private final NoteService service;
	
	public NoteController(NoteService service) 
	{
		this.service = service;
	}
	
	@GetMapping
	public List<Note> getALlNotes()
	{
		return service.GetAllNotes();
	}
	
	@GetMapping("/{id}")
	public Note getNoteById(@PathVariable Long id) 
	{
		return service.getNoteById(id);
	}
	
	@PostMapping
	public Note CreateNote(@RequestBody Note note) 
	{
		return service.saveNote(note);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Note> updateNote(@PathVariable Long id, @RequestBody Note noteDetails) {
	    // 1. Fetch note by id
	    Note note = service.getNoteById(id);
	    
	          

	    // 2. Update fields
	    note.setTitle(noteDetails.getTitle());
	    note.setContent(noteDetails.getContent());

	    // 3. Save updated note
	    Note updatedNote = service.saveNote(note);

	    // 4. Return response
	    return ResponseEntity.ok(updatedNote);
	}

	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) 
	{
		service.deleteNote(id);
		return "Delete Note successfully";
	}
}
