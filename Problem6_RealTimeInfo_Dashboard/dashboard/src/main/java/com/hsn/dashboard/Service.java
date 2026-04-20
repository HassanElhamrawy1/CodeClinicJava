package com.hsn.dashboard;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;
import org.springframework.stereotype.*;
import org.springframework.web.bind.annotation.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.text.DecimalFormat;

@RestController
@EnableAutoConfiguration
public class Service 
{
    
    static ArrayList<Integer> pulsometer = new ArrayList<>();
    static ArrayList<Integer> r = new ArrayList<>();
    static ArrayList<Integer> g = new ArrayList<>();
    static ArrayList<Integer> b = new ArrayList<>();
    static ArrayList<Float> EngineEff = new ArrayList<>();


    String pattern = "###.##";
    DecimalFormat decimalFormat = new DecimalFormat(pattern);

    @CrossOrigin
    @RequestMapping("/data")
    Map home(Service s) 
    {
        /* REST API Service Method here */
    	/* Get the current date and time with timezone */
    	ZonedDateTime now = ZonedDateTime.now();

    	/* Set midnight as the start of the current day (00:00:00) */
    	ZonedDateTime midnight = now.truncatedTo(ChronoUnit.DAYS);

    	/* Calculate the duration (time elapsed) between midnight and now */
    	Duration duration = Duration.between(midnight, now);

    	/* Convert the duration to total seconds passed since midnight */
    	int secondsPassed = (int) duration.getSeconds();

    	/* Create a map to hold the response data as key-value pairs */
    	Map<String, Object> map = new HashMap<>();

    	/* Get the pulsometer value at the index matching seconds passed */
    	map.put("pulsometer", pulsometer.get(secondsPassed));

    	/* Get the red color value at the index matching seconds passed */
    	map.put("r", r.get(secondsPassed));

    	/* Get the green color value at the index matching seconds passed */
    	map.put("g", g.get(secondsPassed));

    	/* Get the blue color value at the index matching seconds passed */
    	map.put("b", b.get(secondsPassed));

    	/* Get the engine efficiency value, formatted as a decimal string */
    	map.put("EngineEff", decimalFormat.format(EngineEff.get(secondsPassed)));

    	/* Return the map as a JSON response to the client */
    	return map;
    }

    public static void loadData()
    {
        String filename = "./dashBoardData.csv";
        File file = new File(filename);
        String[] values = null;
        boolean skipHeader = true;

        try
        {
            Scanner inputStream = new Scanner(file);
            while(inputStream.hasNext())
            {
                String data = inputStream.next();
                if ( skipHeader ) { skipHeader = false; continue;}                
                values = data.split(",");
                pulsometer.add(Integer.parseInt(values[1]));
                EngineEff.add(Float.parseFloat(values[2]));
                r.add(Integer.parseInt(values[3]));
                g.add(Integer.parseInt(values[4]));
                b.add(Integer.parseInt(values[5]));
            }
            inputStream.close();
        }
        catch (FileNotFoundException e)
        {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws Exception 
    {
        loadData();
        SpringApplication.run(Service.class, args);
    }

}