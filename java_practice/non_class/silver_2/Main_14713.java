package silver_2;

import java.io.*;
import java.util.*;

public class Main_14713 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt((br.readLine()));

        StringTokenizer[] sentences = new StringTokenizer[n];
        for(int i=0; i<n; i++) {
            sentences[i] = new StringTokenizer(br.readLine());
        }

        HashMap<String, Integer> nextWords = new HashMap<>();
        for(int i=0; i<n; i++) {
            nextWords.put(sentences[i].nextToken(), i);
        }

        StringTokenizer query = new StringTokenizer(br.readLine());
        while(query.hasMoreTokens()) {
            String word = query.nextToken();
            int idx = nextWords.getOrDefault(word, -1);
            if(idx == -1) {
                System.out.println("Impossible");
                return;
            }

            nextWords.remove(word);
            if(sentences[idx].hasMoreTokens()) {
                nextWords.put(sentences[idx].nextToken(), idx);
            }
        }

        System.out.println(nextWords.isEmpty() ? "Possible" : "Impossible");
    }

}