package com.cdac.acts.wordNumber;

import java.util.Scanner;

public class NumberToWords
{
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		int number = 0, temp = number, digit = 0, ctr = 0;
		String wordNum = "";
		
		System.out.print("Enter a number: ");
		number = scan.nextInt();
		
		if(number<0 || number>99999)
		{
			System.out.println("Number is too BIG! or too SMALL!");
		}
		else
		{	
			temp = number;
			while(temp != 0)
			{
				ctr++;
				digit = temp % 10;
				switch(ctr)
				{
				case 1:
				{
					switch(digit)
					{
					case 1:
					{
						wordNum = " One" + wordNum;
						break;
					}
					case 2:
					{
						wordNum = " Two" + wordNum;
						break;
					}
					case 3:
					{
						wordNum = " Three" + wordNum;
						break;
					}
					case 4:
					{
						wordNum = " Four" + wordNum;
						break;
					}
					case 5:
					{
						wordNum = " Five" + wordNum;
						break;
					}
					case 6:
					{
						wordNum = " Six" + wordNum;
						break;
					}
					case 7:
					{
						wordNum = " Seven" + wordNum;
						break;
					}
					case 8:
					{
						wordNum = " Eight" + wordNum;
						break;
					}
					case 9:
					{
						wordNum = " Nine" + wordNum;
						break;
					}
					}
					break;
				}
				case 2:
				{
					switch(digit)
					{
					case 1:
					{
						wordNum = " Ten" + wordNum;
						break;
					}
					case 2:
					{
						wordNum = " Twenty" + wordNum;
						break;
					}
					case 3:
					{
						wordNum = " Thirty" + wordNum;
						break;
					}
					case 4:
					{
						wordNum = " Fourty" + wordNum;
						break;
					}
					case 5:
					{
						wordNum = " Fifty" + wordNum;
						break;
					}
					case 6:
					{
						wordNum = " Sixty" + wordNum;
						break;
					}
					case 7:
					{
						wordNum = " Seventy" + wordNum;
						break;
					}
					case 8:
					{
						wordNum = " Eighty" + wordNum;
						break;
					}
					case 9:
					{
						wordNum = " Ninety" + wordNum;
						break;
					}
					}
					break;
				}
				case 3:
				{
					switch(digit)
					{
					case 1:
					{
						wordNum = " One Hundred" + wordNum;
						break;
					}
					case 2:
					{
						wordNum = " Two Hundred" + wordNum;
						break;
					}
					case 3:
					{
						wordNum = " Three Hundred" + wordNum;
						break;
					}
					case 4:
					{
						wordNum = " Four Hundred" + wordNum;
						break;
					}
					case 5:
					{
						wordNum = " Five Hundred" + wordNum;
						break;
					}
					case 6:
					{
						wordNum = " Six Hundred" + wordNum;
						break;
					}
					case 7:
					{
						wordNum = " Seven Hundred" + wordNum;
						break;
					}
					case 8:
					{
						wordNum = " Eight Hundred" + wordNum;
						break;
					}
					case 9:
					{
						wordNum = " Nine Hundred" + wordNum;
						break;
					}
					}
					break;
				}
				case 4:
				{
					switch(digit)
					{
					case 1:
					{
						wordNum = " One Thousand" + wordNum;
						break;
					}
					case 2:
					{
						wordNum = " Two Thousand" + wordNum;
						break;
					}
					case 3:
					{
						wordNum = " Three Thousand" + wordNum;
						break;
					}
					case 4:
					{
						wordNum = " Four Thousand" + wordNum;
						break;
					}
					case 5:
					{
						wordNum = " Five Thousand" + wordNum;
						break;
					}
					case 6:
					{
						wordNum = " Six Thousand" + wordNum;
						break;
					}
					case 7:
					{
						wordNum = " Seven Thousand" + wordNum;
						break;
					}
					case 8:
					{
						wordNum = " Eight Thousand" + wordNum;
						break;
					}
					case 9:
					{
						wordNum = " Nine Thousand" + wordNum;
						break;
					}
					}
					break;
				}
				case 5:
				{
					switch(digit)
					{
					case 1:
					{
						wordNum = "Ten Thousand" + wordNum;
						break;
					}
					case 2:
					{
						wordNum = "Twenty Thousand" + wordNum;
						break;
					}
					case 3:
					{
						wordNum = "Thirty Thousand" + wordNum;
						break;
					}
					case 4:
					{
						wordNum = "Fourty Thousand" + wordNum;
						break;
					}
					case 5:
					{
						wordNum = "Fifty Thousand" + wordNum;
						break;
					}
					case 6:
					{
						wordNum = "Sixty Thousand" + wordNum;
						break;
					}
					case 7:
					{
						wordNum = "Seventy Thousand" + wordNum;
						break;
					}
					case 8:
					{
						wordNum = "Eighty Thousand" + wordNum;
						break;
					}
					case 9:
					{
						wordNum = "Ninety Thousand" + wordNum;
						break;
					}
					}
					break;
				}
				}
				temp = temp / 10;
			}
			
			/*if(number < 0)
			{
				wordNum = "Minus" + wordNum;
			}
			else
			{
				wordNum = "Plus" + wordNum;
			}*/
		}
		
		System.out.println(wordNum);
		scan.close();
	}
}
