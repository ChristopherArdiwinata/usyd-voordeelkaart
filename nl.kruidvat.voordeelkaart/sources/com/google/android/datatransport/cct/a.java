package com.google.android.datatransport.cct;

import androidx.annotation.NonNull;
import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import pp.g;

/* JADX INFO: compiled from: CCTDestination.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f14857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f14858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f14859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set<np.c> f14860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f14861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f14862h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final String f14863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14864b;

    static {
        String strA = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f14857c = strA;
        String strA2 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f14858d = strA2;
        String strA3 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f14859e = strA3;
        f14860f = Collections.unmodifiableSet(new HashSet(Arrays.asList(np.c.b("proto"), np.c.b("json"))));
        f14861g = new a(strA, null);
        f14862h = new a(strA2, strA3);
    }

    public a(@NonNull String str, String str2) {
        this.f14863a = str;
        this.f14864b = str2;
    }

    @NonNull
    public static a c(@NonNull byte[] bArr) {
        String str = new String(bArr, Charset.forName(Constants.ENCODING));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }

    @Override // pp.g
    public Set<np.c> a() {
        return f14860f;
    }

    public byte[] b() {
        String str = this.f14864b;
        if (str == null && this.f14863a == null) {
            return null;
        }
        String str2 = this.f14863a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName(Constants.ENCODING));
    }

    public String d() {
        return this.f14864b;
    }

    @NonNull
    public String e() {
        return this.f14863a;
    }

    @Override // pp.f
    public byte[] getExtras() {
        return b();
    }

    @Override // pp.f
    @NonNull
    public String getName() {
        return "cct";
    }
}
