package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.g;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public class UnrecognizedPropertyException extends PropertyBindingException {
    public UnrecognizedPropertyException(g gVar, String str, f fVar, Class<?> cls, String str2, Collection<Object> collection) {
        super(gVar, str, fVar, cls, str2, collection);
    }

    public static UnrecognizedPropertyException y(g gVar, Object obj, String str, Collection<Object> collection) {
        Class<?> cls = obj instanceof Class ? (Class) obj : obj.getClass();
        UnrecognizedPropertyException unrecognizedPropertyException = new UnrecognizedPropertyException(gVar, String.format("Unrecognized field \"%s\" (class %s), not marked as ignorable", str, cls.getName()), gVar.h0(), cls, str, collection);
        unrecognizedPropertyException.e(obj, str);
        return unrecognizedPropertyException;
    }
}
