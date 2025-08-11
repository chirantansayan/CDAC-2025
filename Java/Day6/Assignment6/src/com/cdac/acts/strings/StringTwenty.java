package com.cdac.acts.strings;

import java.util.Scanner;

public class StringTwenty
{
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter a sentence: ");
		String string = scan.nextLine();

		System.out.println("\n-------------- IMMUTABLE string operations ---------------");
		System.out.println("1.  In Upper case                  :- " + string.toUpperCase()                 );
		System.out.println("2.  In Lower case                  :- " + string.toLowerCase()                 );
		System.out.println("3.  Length                         :- " + string.length()                      );
		System.out.println("4.  Third character                :- " + string.charAt(2)                     );
		System.out.println("5.  ASCII value of Third character :- " + string.codePointAt(2)                );
		string = string.trim();
		System.out.println("6.  Trim String                    :- " + string                               );
		System.out.println("7.  Concat String                  :- " + string.concat("World!")              );
		System.out.println("8.  Matches(Hello World)           :- " + string.matches("Hello World")        );
		string = string.replaceAll("Hello", "Sad");
		System.out.println("9.  Replace String(Hello to Sad)   :- " + string                               );
		System.out.println("10. Starts with(h)                 :- " + string.startsWith("h")               );

		System.out.println("\n-------------- Mutable string operations -----------------");
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.append(string);
		System.out.println("1.  Inserted at Fourth position            :- " + stringBuilder.insert(3, " Not")      );
		System.out.println("2.  Fifth character                        :- " + stringBuilder.charAt(4)              );
		System.out.println("3.  ASCII value of Fifth character         :- " + stringBuilder.codePointAt(4)         );
		System.out.println("4.  Sentence from First to Fifth character :- " + stringBuilder.substring(0, 5)        );
		System.out.println("5.  Reverse of sentence                    :- " + stringBuilder.reverse()              );
		stringBuilder.reverse();
		System.out.println("6.  Length                                 :- " + stringBuilder.length()               );
		System.out.println("7.  Replace String(Sad to Happy)           :- " + stringBuilder.replace(0, 3, "Happy") );
		System.out.println("8.  Remove String(Not)                     :- " + stringBuilder.delete(5, 9)           );
		System.out.println("9.  Append String                          :- " + stringBuilder.append(" Happy")       );
		System.out.println("10. Capacity                               :- " + stringBuilder.capacity()             );

		scan.close();
	}
}
