package com.example.metadatos;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.text.SimpleDateFormat;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        BorderPane borderPane = new BorderPane();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        Scene scene = new Scene(borderPane, 320, 240);

        StringBuilder sb = new StringBuilder();

        scene.setOnDragOver(evento->{

            Dragboard db = evento.getDragboard();
            if(db.hasFiles()){
                db.getFiles();
                evento.acceptTransferModes(TransferMode.COPY_OR_MOVE);
            }
            evento.consume();
        });

        scene.setOnDragDropped(evento -> {

            Dragboard db = evento.getDragboard();

            if(db.hasFiles())
            System.out.println("Hecho");
            File file = db.getFiles().get(0);



            try {
                //Para saber el tipo de MIME
                Path path = file.toPath();
                String mimeType = Files.probeContentType(path);

                //Para saber la fecha de creacion
                BasicFileAttributes attr = Files.readAttributes(file.toPath(), BasicFileAttributes.class);

                sb.append("Nombre: ").append(file.getName()).append("\n");
                sb.append("Ruta Absoluta: ").append(file.getAbsolutePath()).append("\n");
                sb.append("Tamaño en bytes: ").append(file.length()).append(" bytes\n");
                sb.append("Tipo de MIME: ").append(mimeType).append("\n");
                sb.append("Fecha de creacion: ").append(attr.creationTime()).append("\n");
                sb.append("Ultima fecha de modificacion: ").append(file.lastModified()).append("\n");
                sb.append("Permiso lectura: ").append(file.canRead()).append("\n");
                sb.append("Permiso escritura: ").append(file.canWrite()).append("\n");
                sb.append("Permiso ejecucion: ").append(file.canExecute()).append("\n");

                System.out.println(sb);

            } catch (IOException e) {
                throw new RuntimeException(e);
            }





//            sb.append("Nombre: ").append(file.getName());


        });
        //sb.append("Nombre: ").append(file.getName().append("\n"))



        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
