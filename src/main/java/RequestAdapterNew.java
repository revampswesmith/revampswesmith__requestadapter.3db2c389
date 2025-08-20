/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import java.io.Serializable;


/**
 * Request scoped helper class for {@link IPageManager}.
 *
 * @author Matej Knopp
 */
public class RequestAdapterNew
{

    public IPageManagerContext context;

    public Set<IManageablePage> touchedPages;

    public List<IManageablePage> pages;

    /**
     * Construct.
     *
     * @param context
     *            The page manager context
     */
    public RequestAdapterNew(IPageManagerContext context)
    {
        this.context = context;
        this.pages = new List<>();
        this.touchedPages = new Set<>();
    }

    public RequestAdapterNew(IPageManagerContext v0, List<IManageablePage> v1, Set<IManageablePage> v2) {
        this.context = v0;
        this.pages = v1;
        this.touchedPages = v2;
    }

    public boolean hasTouched(IManageablePage p) {
        return touchedPages.contains(p);
    }

    /**
     * Returns the page with specified id. The page is then cached by {@link RequestAdapter} during
     * the rest of request processing.
     *
     * @param id
     * @return page instance or <code>null</code> if the page does not exist.
     */
    public IManageablePage getPage(int id) {
        for (IManageablePage p : pages) {
            if (p.getPageId() == id)
                return p;
        }
        return null;
    }


    /**
     * Bind the session
     *
     * @see IPageManagerContext#bind()
     */
    protected void bind()
    {
        context.bind();
    }

    /**
     * @see IPageManagerContext#setSessionAttribute(String, Serializable)
     *
     * @param key
     * @param value
     */
    public void setSessionAttribute(String key, Serializable value)
    {
        context.setSessionAttribute(key, value);
    }

    /**
     * @see IPageManagerContext#getSessionAttribute(String)
     *
     * @param key
     * @return the session attribute
     */
    public Serializable getSessionAttribute( String key)
    {
        return context.getSessionAttribute(key);
    }

    /**
     * @see IPageManagerContext#getSessionId()
     *
     * @return session id
     */
    public String getSessionId()
    {
        return context.getSessionId();
    }

    /**
     *
     * @param id
     * @return null, if not found
     */
    private IManageablePage findPage( int id)
    {
        for (IManageablePage page : pages)
        {
            if (page.getPageId() == id)
            {
                return page;
            }
        }
        return null;
    }

    /**
     *
     * @param page
     */
    public void add(List<IManageablePage> ps)
    {
        for (IManageablePage p : ps) {
            if (!pages.contains(p))
            {
                pages.add(p);
            }
            if (p.isTouched()) {
                touchedPages.add(p);
            }
        }
    }

    /**
     *
     */
    public void commitRequest()
    {
        for (IManageablePage page : pages)
        {
            try
            {
                page.detach();
            }
            catch (Exception e)
            {
                System.out.println("Error detaching page" +  e);
            }
        }
    }
}