package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.g;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public class IgnoredPropertyException extends PropertyBindingException {
    public IgnoredPropertyException(g gVar, String str, f fVar, Class<?> cls, String str2, Collection<Object> collection) {
        super(gVar, str, fVar, cls, str2, collection);
    }

    public static IgnoredPropertyException y(g gVar, Object obj, String str, Collection<Object> collection) {
        Class<?> cls = obj instanceof Class ? (Class) obj : obj.getClass();
        IgnoredPropertyException ignoredPropertyException = new IgnoredPropertyException(gVar, String.format("Ignored field \"%s\" (class %s) encountered; mapper configured not to allow this", str, cls.getName()), gVar.h0(), cls, str, collection);
        ignoredPropertyException.e(obj, str);
        return ignoredPropertyException;
    }
}
