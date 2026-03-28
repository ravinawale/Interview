package com.hackerrank;

import java.io.*;
import java.util.*;


public class LongestSpecialSequence {
	
	public static void main(String[] args) throws IOException {
		int t = 1;
		for (int i_t = 0; i_t < t; i_t++) {
			int n = 7, k = 2;
			String S = "afcbedg";
			int out_ = longest_special_subseq(S, n, k);
			System.out.println(out_);
		}
	}
    
	static int longest_special_subseq(String str, int n, int k) {
		char[] data = str.toCharArray();
		
		for (int i = 0; i < data.length; i++) {
			for (int j = i+1; j < data.length; j++) {
				if(diff(data[i],data[j]) <= k) {
				  //System.out.println(data[i]);
				  //System.out.println(data[j]);
				}
			}
		}
		
		return 0;
	}
	
	public static int diff(char first,char second) {
		int diff=0;
		if(first>second) {
			diff = first-second;
		}else{
			diff = second-first;
		}
		System.out.println("first :"+first+" second :"+second+" Diff :"+diff);
		return diff;
	}
}

