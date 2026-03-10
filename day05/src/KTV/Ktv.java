package KTV;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ktv {
	// 希望用户进行选择，控制台输入
	Scanner sc = new Scanner(System.in);
    ArrayList<String> arrayList = new ArrayList<String>();
	public static void main(String[] args) {
		// 程序主入口
		Ktv keKtv  = new Ktv();
		keKtv.userLogin();
	}

	public void userLogin() {
		while(true) {
			System.out.println("KTV点歌系统");
			System.out.println("1-添加歌曲");
			System.out.println("2-前置歌曲");
			System.out.println("3-置顶歌曲");
			System.out.println("4-退出系统");
			// 提示用户进行控制台的输入
			System.out.println("请输入你的选择");
			int option = sc.nextInt();

			switch (option) {
			case 1:
				addSong();
				break;
			case 2:
				frontingSong();
				break;
			case 3:
				topSong();
				break;
			case 4:
				System.out.println("退出系统");
				System.exit(0);
				break;

			default:
				break;
			}
		}

	}

	public void addSong() {
		System.out.println("请输入要添加的歌曲名");
		String input = sc.next();
		arrayList.add(input);//添加歌曲
		System.out.println("目前歌曲列表的元素有："+arrayList);
	}

	public void frontingSong() {
		System.out.println("请输入要前置的歌曲名");
		String input = sc.next();
		int index = arrayList.indexOf(input);
		if(index==-1) {
			System.out.println("你输入的歌曲不存在");
		}else {
			int sign=index;
			arrayList.remove(index);
			if(arrayList.isEmpty()){
				arrayList.add(0, input);
			}
			else {
				arrayList.add(index-1, input);
			}
			System.out.println("目前歌曲列表的元素有：" + arrayList);
		}
	}

	public void topSong() {
		System.out.println("请输入要置顶的歌曲名");
		String input = sc.next();
		int index = arrayList.indexOf(input);
		if(index==-1) {
			System.out.println("你输入的歌曲不存在");
		}else {
			arrayList.remove(index);
			arrayList.add(0, input);
			System.out.println("目前歌曲列表的元素有："+arrayList);
		}
	}
}
