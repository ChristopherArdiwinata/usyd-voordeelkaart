package uo;

import com.fasterxml.jackson.databind.JsonMappingException;

/* JADX INFO: compiled from: NullValueProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public interface r {
    default Object b(ro.g gVar) throws JsonMappingException {
        return d(gVar);
    }

    Object d(ro.g gVar) throws JsonMappingException;
}
