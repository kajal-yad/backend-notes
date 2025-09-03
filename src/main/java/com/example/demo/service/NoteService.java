package com.example.demo.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Note;
import com.example.demo.repository.NoteRepository;

@Service
public class NoteService {
	
	private final NoteRepository noteRepo;
	
	public NoteService(NoteRepository noteRepo) 
	{
		this.noteRepo = noteRepo;
	}
	
	public List<Note> GetAllNotes(){return noteRepo.findAll(); }
	public Note getNoteById(Long id) {return noteRepo.findById(id).orElse(null);}
	public Note saveNote(Note note) {return noteRepo.save(note);}
	public void deleteNote(Long id) {noteRepo.deleteById(id);}
}
