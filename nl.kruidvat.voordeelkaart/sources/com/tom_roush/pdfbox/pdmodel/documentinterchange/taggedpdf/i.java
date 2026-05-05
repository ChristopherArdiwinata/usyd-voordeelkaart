package com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf;

import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: StandardStructureTypes.java */
/* JADX INFO: loaded from: classes5.dex */
public class i {
    public static final String A = "TH";
    public static final String B = "TD";
    public static final String C = "THead";
    public static final String D = "TBody";
    public static final String E = "TFoot";
    public static final String F = "Span";
    public static final String G = "Quote";
    public static final String H = "Note";
    public static final String I = "Reference";
    public static final String J = "BibEntry";
    public static final String K = "Code";
    public static final String L = "Link";
    public static final String M = "Annot";
    public static final String N = "Ruby";
    public static final String O = "RB";
    public static final String P = "RT";
    public static final String Q = "RP";
    public static final String R = "Warichu";
    public static final String S = "WT";
    public static final String T = "WP";
    public static final String U = "Figure";
    public static final String V = "Formula";
    public static final String W = "Form";
    public static List<String> X = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f21740a = "Document";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f21741b = "Part";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f21742c = "Art";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f21743d = "Sect";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f21744e = "Div";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f21745f = "BlockQuote";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f21746g = "Caption";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f21747h = "TOC";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f21748i = "TOCI";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f21749j = "Index";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f21750k = "NonStruct";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f21751l = "Private";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f21752m = "P";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f21753n = "H";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f21754o = "H1";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f21755p = "H2";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f21756q = "H3";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f21757r = "H4";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f21758s = "H5";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f21759t = "H6";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f21760u = "L";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f21761v = "LI";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f21762w = "Lbl";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f21763x = "LBody";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f21764y = "Table";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f21765z = "TR";

    static {
        for (Field field : i.class.getFields()) {
            if (Modifier.isFinal(field.getModifiers())) {
                try {
                    X.add(field.get(null).toString());
                } catch (IllegalAccessException e11) {
                    Log.e("PdfBox-Android", e11.getMessage(), e11);
                } catch (IllegalArgumentException e12) {
                    Log.e("PdfBox-Android", e12.getMessage(), e12);
                }
            }
        }
        Collections.sort(X);
    }

    private i() {
    }
}
