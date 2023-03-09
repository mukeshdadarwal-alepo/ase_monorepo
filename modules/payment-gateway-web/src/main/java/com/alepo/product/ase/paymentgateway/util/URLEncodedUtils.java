/*
 * Alepo Copyright
 */
// All rights reserved.
//
// Redistribution and use in source and binary forms, with or without
// modification, are permitted provided that the following conditions are met:
// * Redistributions of source code must retain the above copyright
// notice, this list of conditions and the following disclaimer.
// * Redistributions in binary form must reproduce the above copyright
// notice, this list of conditions and the following disclaimer in the
// documentation and/or other materials provided with the distribution.
// * Neither the name of Richard Kennard nor the
// names of its contributors may be used to endorse or promote products
// derived from this software without specific prior written permission.
//
// THIS SOFTWARE IS PROVIDED BY RICHARD KENNARD ''AS IS'' AND ANY
// EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
// WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
// DISCLAIMED. IN NO EVENT SHALL RICHARD KENNARD BE LIABLE FOR ANY
// DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
// (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
// LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
// ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
// (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
// SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
package com.alepo.product.ase.paymentgateway.util;

import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import org.apache.commons.httpclient.NameValuePair;


public class URLEncodedUtils
{

    private static final char QP_SEP_A = '&';
    private static final char QP_SEP_S = ';';
    private static final String NAME_VALUE_SEPARATOR = "=";
    /**
     * Query parameter separators.
     */
    private static final char[] QP_SEPS = new char[]
        {QP_SEP_A, QP_SEP_S};
    /**
     * Query parameter separator pattern.
     */
    private static final String QP_SEP_PATTERN = "[" + new String(QP_SEPS) + "]";


    /**
     * Returns a list of {@link NameValuePair NameValuePairs} as built from the URI's
     * query portion. For example, a URI of http://example.org/path/to/file?a=1&b=2&c=3
     * would return a list of three NameValuePairs, one for a=1, one for b=2, and one for
     * c=3. By convention, {@code '&'} and {@code ';'} are accepted as parameter
     * separators.
     * <p>
     * This is typically used while parsing an HTTP PUT.
     * 
     * This API is currently used for testing.
     * 
     * @param uri
     *            URI to parse.
     * @param charset
     *            Charset name to use while parsing the query.
     * @returns the list of {@link NameValuePair} as built from the URI's query portion.
     */
    public static List<NameValuePair> parse(final URI uri, final String charset)
    {
        final String query = uri.getRawQuery();
        if (query != null && query.length() > 0)
        {
            final List<NameValuePair> result = new ArrayList<NameValuePair>();
            final Scanner scanner = new Scanner(query);
            parse(result, scanner, QP_SEP_PATTERN, charset);
            return result;
        }
        return Collections.emptyList();
    }


    /**
     * Adds all parameters within the scanner to the list of <code>parameters</code> as
     * encoded by <code>encoding</code>. For example, a scanner containing the string
     * <code>a=1&b=2&c=3</code> would add the {@link NameValuePair NameValuePairs} a=1,
     * b=2, and c=3 to the list of parameters.
     * 
     * @param parameters
     *            List to add parameters.
     * @param scanner
     *            Input that contains the parameters to parse.
     * @param parameterSepartorPattern
     *            The pattern string for parameter separators via convention.
     *            {@code "[&;]"}
     * @param charset
     *            Charset name to use while parsing the query.
     */
    public static void parse(final List<NameValuePair> parameters, final Scanner scanner,
            final String parameterSepartorPattern, final String charset)
    {
        scanner.useDelimiter(parameterSepartorPattern);
        while (scanner.hasNext())
        {
            String name = null;
            String value = null;
            final String token = scanner.next();
            final int i = token.indexOf(NAME_VALUE_SEPARATOR);
            if (i != -1)
            {
                name = decodeFormFields(token.substring(0, i).trim(), charset);
                value = decodeFormFields(token.substring(i + 1).trim(), charset);
            }
            else
            {
                name = decodeFormFields(token.trim(), charset);
            }
            parameters.add(new NameValuePair(name, value));
        }
    }


    /**
     * Decode/unescape the www-url-form-encoded content.
     * 
     * @param content
     *            The content to decode, will decode '+' as space.
     * @param charset
     *            The charset to use.
     * @returns the encoded string.
     */
    private static String decodeFormFields(final String content, final String charset)
    {
        if (content == null)
        {
            return null;
        }
        return urlDecode(content, charset != null ? Charset.forName(charset) : Charset.forName("UTF-8"), true);
    }


    /**
     * Decode/unescape the portion of a URL to use with the query part.
     * {@code plusAsBlank} is true.
     * 
     * @param content
     *            The portion to decode.
     * @param charset
     *            The charset to use.
     * @param plusAsBlank
     *            if {@code true}, then convert '+' to space (e.g. for
     *            www-url-form-encoded content), or else leave as it is.
     * @returns the encoded string.
     */
    private static String urlDecode(final String content, final Charset charset, final boolean plusAsBlank)
    {
        if (content == null)
        {
            return null;
        }
        final ByteBuffer bb = ByteBuffer.allocate(content.length());
        final CharBuffer cb = CharBuffer.wrap(content);
        while (cb.hasRemaining())
        {
            final char c = cb.get();
            if (c == '%' && cb.remaining() >= 2)
            {
                final char uc = cb.get();
                final char lc = cb.get();
                final int u = Character.digit(uc, 16);
                final int l = Character.digit(lc, 16);
                if (u != -1 && l != -1)
                {
                    bb.put((byte) ((u << 4) + l));
                }
                else
                {
                    bb.put((byte) '%');
                    bb.put((byte) uc);
                    bb.put((byte) lc);
                }
            }
            else if (plusAsBlank && c == '+')
            {
                bb.put((byte) ' ');
            }
            else
            {
                bb.put((byte) c);
            }
        }
        bb.flip();
        return charset.decode(bb).toString();
    }
}
