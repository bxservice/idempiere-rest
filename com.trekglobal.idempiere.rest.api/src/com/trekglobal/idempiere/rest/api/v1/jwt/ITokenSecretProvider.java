/**********************************************************************
* This file is part of iDempiere ERP Open Source                      *
* http://www.idempiere.org                                            *
*                                                                     *
* Copyright (C) Contributors                                          *
*                                                                     *
* This program is free software; you can redistribute it and/or       *
* modify it under the terms of the GNU General Public License         *
* as published by the Free Software Foundation; either version 2      *
* of the License, or (at your option) any later version.              *
*                                                                     *
* This program is distributed in the hope that it will be useful,     *
* but WITHOUT ANY WARRANTY; without even the implied warranty of      *
* MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the        *
* GNU General Public License for more details.                        *
*                                                                     *
* You should have received a copy of the GNU General Public License   *
* along with this program; if not, write to the Free Software         *
* Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston,          *
* MA 02110-1301, USA.                                                 *
*                                                                     *
* Contributors:                                                       *
* - Trek Global Corporation                                           *
* - Heng Sin Low                                                      *
**********************************************************************/
package com.trekglobal.idempiere.rest.api.v1.jwt;

/**
 * token secret provider interface
 * @author hengsin
 *
 */
public interface ITokenSecretProvider {
	/**
	 * 
	 * @return token secret
	 */
	public String getSecret();

	public default String getKeyId() {
		return "idempiere";
	}

	public default String getIssuer() {
		return "idempiere.org";
	}

	/**
	 * Replace the token secret with a new one, all tokens signed with the previous secret become invalid.<br/>
	 * Providers that can't change their secret (for example because it is managed outside iDempiere)
	 * must not override this method.
	 * @param trxName transaction name, may be null
	 * @throws UnsupportedOperationException if the provider does not support secret rotation
	 */
	public default void rotateSecret(String trxName) {
		throw new UnsupportedOperationException(getClass().getName() + " does not support secret rotation");
	}

}
