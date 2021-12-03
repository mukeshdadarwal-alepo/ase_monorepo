/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler.listener.impl.audit;

import com.alepo.se.administrator.model.ActionLog;

import java.util.LinkedList;
import java.util.Map;

// TODO: Auto-generated Javadoc
/**
 * The class DelegateThreadObject is used to set and return the delegate
 * response status.
 */
public class AuditTrailThreadObject {

	private LinkedList<ActionLog> list = new LinkedList<>();

	public LinkedList<ActionLog> getList() {
		return list;
	}

	public void setList(LinkedList<ActionLog> list) {
		this.list = list;
	}

	public void add(ActionLog list) {
		this.list.add(list);
	}

	public void clearList() {
		this.list.clear();
	}
}
