package com.test3;
import java.io.*;
public class DiaryMgmt {
        public void writeNote(String fileName, String note){
            fileName = "my_diary.txt";
            File path = new File("C:\\Users\\risha\\IdeaProjects\\javaFundamentals\\src\\main\\resources\\" + fileName);
            if(note==null){
                System.out.println("Note cannot be null");
                return;
            }
            String str = note;
            if(!path.exists()){
                System.out.println("Path doesn't exist so creating it");
                try {
                    boolean createStatus=path.createNewFile();
                    System.out.println("New file created: " + createStatus);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            if(path.exists()&&path.isFile()){
                try(FileOutputStream fos = new FileOutputStream(path, true)) {
                    fos.write(note.getBytes());
                    fos.write("\n".getBytes());
                }  catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        public void createBackup(String sourceFile, String backupFile){
            try (
                    InputStream in = new FileInputStream(sourceFile);
                    OutputStream out = new FileOutputStream(backupFile);
            ) {
                byte[] buffer = new byte[1024];
                int bytesRead;

                while ((bytesRead = in.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }

                System.out.println("File copied successfully!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public static void main(String[] args) {
            DiaryMgmt diary = new DiaryMgmt();

            // Sample messages to append
            String[] sampleMessages = {
                    "Entry 1: Today I started learning Java File I/O.",
                    "Entry 2: It was a bit confusing, but I'm getting the hang of it.",
                    "Entry 3: I successfully created and copied a file!"
            };

            String diaryFileName = "my_diary.txt";
            String backupFileName = "diary_backup.txt";

            // Write all sample messages to the diary
            System.out.println("Writing entries to diary...");
            for (String message : sampleMessages) {
                try {
                    diary.writeNote(diaryFileName, message);
                    System.out.println("Added: " + message);
                } catch (Exception e) {
                    System.out.println("Error: Could not save note.");
                }
            }

            // Create backup of the diary
            System.out.println("\nCreating backup...");
            try {
                String sourcePath = "C:\\Users\\risha\\IdeaProjects\\javaFundamentals\\src\\main\\resources\\" + diaryFileName;
                String backupPath = "C:\\Users\\risha\\IdeaProjects\\javaFundamentals\\src\\main\\resources\\" + backupFileName;
                diary.createBackup(sourcePath, backupPath);
                System.out.println("Backup created successfully: " + backupFileName);
            } catch (Exception e) {
                System.out.println("Error: Could not create backup.");
            }
        }
        }

