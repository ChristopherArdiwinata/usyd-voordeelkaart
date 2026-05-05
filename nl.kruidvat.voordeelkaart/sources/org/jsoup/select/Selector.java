package org.jsoup.select;

import org.jsoup.nodes.m;

/* JADX INFO: loaded from: classes6.dex */
public class Selector {

    public static class SelectorParseException extends IllegalStateException {
        public SelectorParseException(String str) {
            super(str);
        }

        public SelectorParseException(String str, Object... objArr) {
            super(String.format(str, objArr));
        }
    }

    public static d a(String str) {
        return h.v0(str);
    }

    public static cj0.d b(String str, m mVar) {
        zi0.b.g(str);
        return c(a(str), mVar);
    }

    public static cj0.d c(d dVar, m mVar) {
        zi0.b.i(dVar);
        zi0.b.i(mVar);
        return a.a(dVar, mVar);
    }
}
