package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.modiface.mfecommon.utils.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import uo.v;
import vo.z;

/* JADX INFO: loaded from: classes4.dex */
public class UnresolvedForwardReference extends JsonMappingException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private z f14842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<v> f14843e;

    public UnresolvedForwardReference(g gVar, String str, f fVar, z zVar) {
        super(gVar, str, fVar);
        this.f14842d = zVar;
    }

    @Override // com.fasterxml.jackson.databind.JsonMappingException, com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (this.f14843e == null) {
            return message;
        }
        StringBuilder sb2 = new StringBuilder(message);
        Iterator<v> it = this.f14843e.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().toString());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(h.f20778d);
        return sb2.toString();
    }

    public void u(Object obj, Class<?> cls, f fVar) {
        this.f14843e.add(new v(obj, cls, fVar));
    }

    @Override // java.lang.Throwable
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public synchronized UnresolvedForwardReference fillInStackTrace() {
        return this;
    }

    public z x() {
        return this.f14842d;
    }

    public Object y() {
        return this.f14842d.c().f39833c;
    }

    public UnresolvedForwardReference z() {
        super.fillInStackTrace();
        return this;
    }

    public UnresolvedForwardReference(g gVar, String str) {
        super(gVar, str);
        this.f14843e = new ArrayList();
    }
}
