package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.databind.JsonMappingException;
import ro.c;
import ro.k;
import yo.u;

/* JADX INFO: loaded from: classes4.dex */
public class InvalidDefinitionException extends JsonMappingException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final k f14844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient c f14845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient u f14846f;

    protected InvalidDefinitionException(g gVar, String str, k kVar) {
        super(gVar, str);
        this.f14844d = kVar;
        this.f14845e = null;
        this.f14846f = null;
    }

    public static InvalidDefinitionException u(e eVar, String str, c cVar, u uVar) {
        return new InvalidDefinitionException(eVar, str, cVar, uVar);
    }

    public static InvalidDefinitionException v(e eVar, String str, k kVar) {
        return new InvalidDefinitionException(eVar, str, kVar);
    }

    public static InvalidDefinitionException x(g gVar, String str, c cVar, u uVar) {
        return new InvalidDefinitionException(gVar, str, cVar, uVar);
    }

    public static InvalidDefinitionException y(g gVar, String str, k kVar) {
        return new InvalidDefinitionException(gVar, str, kVar);
    }

    protected InvalidDefinitionException(e eVar, String str, k kVar) {
        super(eVar, str);
        this.f14844d = kVar;
        this.f14845e = null;
        this.f14846f = null;
    }

    protected InvalidDefinitionException(g gVar, String str, c cVar, u uVar) {
        super(gVar, str);
        this.f14844d = cVar == null ? null : cVar.z();
        this.f14845e = cVar;
        this.f14846f = uVar;
    }

    protected InvalidDefinitionException(e eVar, String str, c cVar, u uVar) {
        super(eVar, str);
        this.f14844d = cVar == null ? null : cVar.z();
        this.f14845e = cVar;
        this.f14846f = uVar;
    }
}
