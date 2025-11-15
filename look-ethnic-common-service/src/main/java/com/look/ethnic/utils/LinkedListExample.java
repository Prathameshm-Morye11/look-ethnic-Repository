package com.look.ethnic.utils;

public class LinkedListExample {

	Node head;

	// Add a node at the end
	public void add(int data) {
		Node newNode = new Node(data);

		// If list is empty
		if (head == null) {
			head = newNode;
			return;
		}

		// Traverse to the end and add the node
		Node current = head;
		while (current.next != null) {
			current = current.next;
		}

		current.next = newNode;
	}

	public void remove(int key) {
		Node current = head, prev = null;

		// If head holds the key
		if (current != null && current.data == key) {
			head = current.next;
			return;
		}

		// Search for the key
		while (current != null && current.data != key) {
			prev = current;
			current = current.next;
		}

		// If key was not present
		if (current == null)
			return;

		// Remove the node
		prev.next = current.next;
	}

	public void printList() {
		Node current = head;

		while (current != null) {
			System.out.print(current.data + " -> ");
			current = current.next;
		}

		System.out.println("null");
	}

	public static void main(String[] args) {
		LinkedListExample list = new LinkedListExample();

		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);

		System.out.print("Initial List: ");
		list.printList(); // 10 -> 20 -> 30 -> 40 -> null

		list.remove(20);
		System.out.print("After removing 20: ");
		list.printList(); // 10 -> 30 -> 40 -> null

		list.remove(10);
		System.out.print("After removing 10: ");
		list.printList(); // 30 -> 40 -> null

	}
}
