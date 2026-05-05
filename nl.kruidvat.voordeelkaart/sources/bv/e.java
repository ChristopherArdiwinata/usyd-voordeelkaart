package bv;

import java.util.Stack;

/* JADX INFO: compiled from: TrimmedThrowableData.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StackTraceElement[] f11421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f11422d;

    private e(String str, String str2, StackTraceElement[] stackTraceElementArr, e eVar) {
        this.f11419a = str;
        this.f11420b = str2;
        this.f11421c = stackTraceElementArr;
        this.f11422d = eVar;
    }

    public static e a(Throwable th2, d dVar) {
        Stack stack = new Stack();
        while (th2 != null) {
            stack.push(th2);
            th2 = th2.getCause();
        }
        e eVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            eVar = new e(th3.getLocalizedMessage(), th3.getClass().getName(), dVar.a(th3.getStackTrace()), eVar);
        }
        return eVar;
    }
}
