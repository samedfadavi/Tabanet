package com.tba.pm;

import android.os.AsyncTask;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class FileDownloadTask extends AsyncTask<String, Void, Void> {

    File destination;

    public FileDownloadTask(File destination) {
        this.destination = destination;
    }

    @Override
    protected Void doInBackground(String... urls) {
        HttpURLConnection conn = null;
        try {
            URL url = new URL(urls[0]);
            conn = (HttpURLConnection) url.openConnection();
            conn.setDoInput(true);
            conn.connect();
destination.createNewFile();


            InputStream is = conn.getInputStream();
            FileOutputStream fos = new FileOutputStream(destination);

            byte[] bytes = new byte[1024];
           int  read ;

            while ((read=is.read(bytes))!=-1) {
                fos.write(bytes,0,read);
            }

            fos.flush();
            fos.close();
            is.close();
        }  catch (IOException e) {
            e.printStackTrace();
        } finally {
            if(conn != null) {
                conn.disconnect();
            }
        }
        return null;
    }
}