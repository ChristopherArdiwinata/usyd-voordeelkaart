package com.modiface.mfemakeupkit.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes4.dex */
public enum a {
    v33("v3.3"),
    v35("v3.5"),
    v36("v3.6");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0289a f21051b = new C0289a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21056a;

    /* JADX INFO: renamed from: com.modiface.mfemakeupkit.utils.a$a, reason: collision with other inner class name */
    public static final class C0289a {
        public /* synthetic */ C0289a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(String version) {
            s.i(version, "version");
            switch (version.hashCode()) {
                case 3565826:
                    if (version.equals("v3.3")) {
                        return a.v33;
                    }
                    return null;
                case 3565827:
                default:
                    return null;
                case 3565828:
                    if (version.equals("v3.5")) {
                        return a.v35;
                    }
                    return null;
                case 3565829:
                    if (version.equals("v3.6")) {
                        return a.v36;
                    }
                    return null;
            }
        }

        private C0289a() {
        }
    }

    a(String str) {
        this.f21056a = str;
    }

    public final String b() {
        return this.f21056a;
    }
}
