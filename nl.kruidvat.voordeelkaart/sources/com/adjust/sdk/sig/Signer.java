package com.adjust.sdk.sig;

import android.content.Context;
import android.os.Build;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class Signer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13394a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f13395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f13396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f13397d;

    public static String getVersion() {
        return "3.62.0";
    }

    public final synchronized void a() {
        if (this.f13394a) {
            return;
        }
        this.f13395b = new d();
        this.f13397d = new c(Build.VERSION.SDK_INT);
        this.f13396c = new NativeLibHelper();
        this.f13394a = true;
    }

    public synchronized void onResume() {
        a();
        d dVar = this.f13395b;
        a aVar = this.f13396c;
        dVar.getClass();
        if (!d.f13399a) {
            ((NativeLibHelper) aVar).a();
        }
    }

    public synchronized void sign(Context context, Map<String, String> map, String str, String str2) {
        a();
        d dVar = this.f13395b;
        c cVar = this.f13397d;
        a aVar = this.f13396c;
        dVar.getClass();
        d.a(context, cVar, aVar, map, str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0191 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x0001, B:5:0x000f, B:10:0x001b, B:12:0x0030, B:15:0x0055, B:17:0x0081, B:19:0x008d, B:21:0x0095, B:23:0x009d, B:25:0x00a5, B:28:0x00af, B:29:0x016c, B:30:0x0174, B:32:0x0191, B:33:0x01b2), top: B:38:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void sign(android.content.Context r10, java.util.Map<java.lang.String, java.lang.String> r11, java.util.Map<java.lang.String, java.lang.String> r12, java.util.Map<java.lang.String, java.lang.String> r13) {
        /*
            Method dump skipped, instruction units count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adjust.sdk.sig.Signer.sign(android.content.Context, java.util.Map, java.util.Map, java.util.Map):void");
    }
}
