package org.jsoup.nodes;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.jsoup.nodes.f;

/* JADX INFO: compiled from: NodeUtils.java */
/* JADX INFO: loaded from: classes6.dex */
final class v {
    static f.a a(t tVar) {
        f fVarR = tVar.R();
        return fVarR != null ? fVarR.G1() : new f("").G1();
    }

    static org.jsoup.parser.r b(t tVar) {
        f fVarR = tVar.R();
        return fVarR != null ? fVarR.J1() : new org.jsoup.parser.r(new org.jsoup.parser.m());
    }

    static <T extends t> Spliterator<T> c(Iterator<T> it) {
        return Spliterators.spliteratorUnknownSize(it, 273);
    }

    static <T extends t> Stream<T> d(t tVar, Class<T> cls) {
        return StreamSupport.stream(c(new u(tVar, cls)), false);
    }
}
