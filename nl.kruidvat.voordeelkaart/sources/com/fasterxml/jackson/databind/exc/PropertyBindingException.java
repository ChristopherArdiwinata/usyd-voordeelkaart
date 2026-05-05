package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.g;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PropertyBindingException extends MismatchedInputException {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final Class<?> f14852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final String f14853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final Collection<Object> f14854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected transient String f14855h;

    protected PropertyBindingException(g gVar, String str, f fVar, Class<?> cls, String str2, Collection<Object> collection) {
        super(gVar, str, fVar);
        this.f14852e = cls;
        this.f14853f = str2;
        this.f14854g = collection;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException
    public String d() {
        String str = this.f14855h;
        if (str != null || this.f14854g == null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(100);
        int size = this.f14854g.size();
        if (size != 1) {
            sb2.append(" (");
            sb2.append(size);
            sb2.append(" known properties: ");
            Iterator<Object> it = this.f14854g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                sb2.append('\"');
                sb2.append(String.valueOf(it.next()));
                sb2.append('\"');
                if (sb2.length() > 1000) {
                    sb2.append(" [truncated]");
                    break;
                }
                if (it.hasNext()) {
                    sb2.append(", ");
                }
            }
        } else {
            sb2.append(" (one known property: \"");
            sb2.append(String.valueOf(this.f14854g.iterator().next()));
            sb2.append('\"');
        }
        sb2.append("])");
        String string = sb2.toString();
        this.f14855h = string;
        return string;
    }
}
