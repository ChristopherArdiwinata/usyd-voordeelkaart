package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class u8 implements r8 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static u8 f15703d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentObserver f15705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15706c;

    private u8() {
        this.f15706c = false;
        this.f15704a = null;
        this.f15705b = null;
    }

    static u8 c(Context context) {
        u8 u8Var;
        synchronized (u8.class) {
            try {
                if (f15703d == null) {
                    f15703d = b7.d.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new u8(context) : new u8();
                }
                u8 u8Var2 = f15703d;
                if (u8Var2 != null && u8Var2.f15705b != null && !u8Var2.f15706c) {
                    try {
                        context.getContentResolver().registerContentObserver(d8.f15324a, true, f15703d.f15705b);
                        ((u8) ct.o.n(f15703d)).f15706c = true;
                    } catch (SecurityException e11) {
                        Log.e("GservicesLoader", "Unable to register Gservices content observer", e11);
                    }
                }
                u8Var = (u8) ct.o.n(f15703d);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return u8Var;
    }

    static synchronized void e() {
        Context context;
        try {
            u8 u8Var = f15703d;
            if (u8Var != null && (context = u8Var.f15704a) != null && u8Var.f15705b != null && u8Var.f15706c) {
                context.getContentResolver().unregisterContentObserver(f15703d.f15705b);
            }
            f15703d = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.r8
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final String b(final String str) {
        Context context = this.f15704a;
        if (context != null && !i8.b(context)) {
            try {
                return (String) r8.a(new q8() { // from class: com.google.android.gms.internal.measurement.t8
                    @Override // com.google.android.gms.internal.measurement.q8
                    public final /* synthetic */ Object zza() {
                        return this.f15674a.f(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e11) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(str), e11);
            }
        }
        return null;
    }

    final /* synthetic */ String f(String str) {
        return c8.a(((Context) ct.o.n(this.f15704a)).getContentResolver(), str, null);
    }

    private u8(Context context) {
        this.f15706c = false;
        this.f15704a = context;
        this.f15705b = new s8(this, null);
    }
}
