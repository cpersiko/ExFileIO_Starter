/* File I/O Exercise for CS 111B

   From the computer and mathematical occupations in EmploymentDataSF_2024.csv,
   which occupation has the most workers (highest "Employment"), and what is their median annual wage? 
   Print that on the screen.

   Also, save to a separate file: the header line and all data for occupations with more than 5,000 workers.

   Please write your program below to do all of the above.
   Your program should work even if the data in the file were different. So don't assume that most common computer occupation in SF is Software developers. 
   Write your program to look at the data to figure this out.

   The code below is meant to help you get started, but
   PLEASE CHANGE THIS CODE AS MUCH AS YOU WANT, TO MAKE IT WORK FOR YOU.
*/

import java.io.*;
import java.util.Scanner;

class Main 
{
  public static void main(String[] args) 
  {
    final String DATA_FILENAME = "EmploymentDataSF_2024.csv";
    Scanner fin;
    String lineIn; // To store one line at a time from the file
    String[] lineData; // To store an array of data from one line of the file

    try
    {
      // Set up file input reader and open file:
      fin = new Scanner(new File(DATA_FILENAME));  
      // input the first (header) line from the file.  
      lineIn = fin.nextLine(); 
      // split on commas, put individual values into lineData array:
      lineData = lineIn.split(","); 

      // THIS IS JUST A DEMO EXAMPLE FOR YOU TO CHANGE:
      System.out.println("The first column header is: " + lineData[0]);
      System.out.println("The second column header is: " + lineData[1] + " which means 'Number of Workers'");
    }
    catch(IOException e)
    {  // handle file i/o errors:
      System.out.println("Unable to open file: " + DATA_FILENAME);
      System.out.println(e.getMessage());
      return; // end the program
    }
    catch(Exception e)
    {  // handle other errors:
      System.out.println("The file " + DATA_FILENAME + " isn't in the right format:");
      System.out.println(e.getMessage() + "\nOutput file is probably incomplete.");
    }
  }
}

/*  PLEASE REPLACE THE FOLLOWING SAMPLE OUTPUT WITH 
    THE OUTPUT FROM _YOUR_ PROGRAM.
    
** When EmploymentDataSF_2024.csv is complete and in the expected directory: **
Welcome to the Employment Data Analyzer.
Enter name of output file to create:
popularJobs.csv
The most common computer occupation in SF is 'Software Developers (15-1252)', with a median annual wage of $174,910
Data for occupations with more than 5,000 workers saved to popularJobs.csv

** After that, popularJobs.csv contains the following: **
Occupation (SOC code),Employment (1),Hourly median wage,Annual median wage (2),Employment per 1000 jobs,Location Quotient
Computer Systems Analysts (15-1211),10950,69.92 ,145440,4.55,1.4
Computer User Support Specialists (15-1232),9720,40.87 ,85010,4.042,0.9
Computer Network Architects (15-1241),5340,74.75 ,155480,2.221,1.9
Network and Computer Systems Administrators (15-1244),5370,61.07 ,127030,2.233,1.1
Software Developers (15-1252),76900,84.09 ,174910,31.964,3
Software Quality Assurance Analysts and Testers (15-1253),7910,67.11 ,139580,3.289,2.5
Web and Digital Interface Designers (15-1255),7930,77.39 ,160980,3.295,4.6
Computer Occupations: All Other (15-1299),18680,75.66 ,157380,7.767,2.7
Data Scientists (15-2051),9350,79.95 ,166300,3.888,2.6

** When EmploymentDataSF_2024.csv is not saved in the right place: ** 
Welcome to the Employment Data Analyzer.
Unable to open file: EmploymentDataSF_2024.csv
EmploymentDataSF_2024.csv (No such file or directory)

** When EmploymentDataSF_2024.csv has an incomplete line: **
Welcome to the Employment Data Analyzer.
Enter name of output file to create:
popularJobs.csv
The file EmploymentDataSF_2024.csv isn't in the right format:
6 values should be in each line, separated by commas.
Output file is probably incomplete.

*/
