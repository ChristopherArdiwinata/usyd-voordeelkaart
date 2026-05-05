package org.jsoup.parser;

import com.adyen.threeds2.R;
import org.jsoup.nodes.f;
import org.jsoup.parser.i0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TokeniserState.java */
/* JADX INFO: loaded from: classes6.dex */
abstract class n0 {
    private static final char eof = 65535;
    public static final n0 Data = new k("Data", 0);
    public static final n0 CharacterReferenceInData = new n0("CharacterReferenceInData", 1) { // from class: org.jsoup.parser.n0.v
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            n0.n(m0Var, n0.Data);
        }
    };
    public static final n0 Rcdata = new n0("Rcdata", 2) { // from class: org.jsoup.parser.n0.g0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cR1 = lVar.R1();
            if (cR1 == 0) {
                m0Var.u(this);
                lVar.I();
                m0Var.l(n0.replacementChar);
            } else {
                if (cR1 == '&') {
                    m0Var.a(n0.CharacterReferenceInRcdata);
                    return;
                }
                if (cR1 == '<') {
                    m0Var.a(n0.RcdataLessthanSign);
                } else if (cR1 != 65535) {
                    m0Var.m(lVar.n0());
                } else {
                    m0Var.n(new i0.f());
                }
            }
        }
    };
    public static final n0 CharacterReferenceInRcdata = new n0("CharacterReferenceInRcdata", 3) { // from class: org.jsoup.parser.n0.r0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            n0.n(m0Var, n0.Rcdata);
        }
    };
    public static final n0 Rawtext = new n0("Rawtext", 4) { // from class: org.jsoup.parser.n0.c1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            n0.p(m0Var, lVar, this, n0.RawtextLessthanSign);
        }
    };
    public static final n0 ScriptData = new n0("ScriptData", 5) { // from class: org.jsoup.parser.n0.m1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            n0.p(m0Var, lVar, this, n0.ScriptDataLessthanSign);
        }
    };
    public static final n0 PLAINTEXT = new n0("PLAINTEXT", 6) { // from class: org.jsoup.parser.n0.n1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cR1 = lVar.R1();
            if (cR1 == 0) {
                m0Var.u(this);
                lVar.I();
                m0Var.l(n0.replacementChar);
            } else if (cR1 != 65535) {
                m0Var.m(lVar.T0(n0.nullChar));
            } else {
                m0Var.n(new i0.f());
            }
        }
    };
    public static final n0 TagOpen = new n0("TagOpen", 7) { // from class: org.jsoup.parser.n0.o1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cR1 = lVar.R1();
            if (cR1 == '!') {
                m0Var.a(n0.MarkupDeclarationOpen);
                return;
            }
            if (cR1 == '/') {
                m0Var.a(n0.EndTagOpen);
                return;
            }
            if (cR1 == '?') {
                if (m0Var.f58874g == f.a.EnumC0907a.xml) {
                    m0Var.a(n0.MarkupProcessingOpen);
                    return;
                } else {
                    m0Var.f();
                    m0Var.x(n0.BogusComment);
                    return;
                }
            }
            if (lVar.f2()) {
                m0Var.i(true);
                m0Var.x(n0.TagName);
            } else {
                m0Var.u(this);
                m0Var.l('<');
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 EndTagOpen = new n0("EndTagOpen", 8) { // from class: org.jsoup.parser.n0.p1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (lVar.T1()) {
                m0Var.s(this);
                m0Var.m("</");
                m0Var.x(n0.Data);
            } else if (lVar.f2()) {
                m0Var.i(false);
                m0Var.x(n0.TagName);
            } else if (lVar.b2('>')) {
                m0Var.u(this);
                m0Var.a(n0.Data);
            } else {
                m0Var.u(this);
                m0Var.f();
                m0Var.f58880m.s('/');
                m0Var.x(n0.BogusComment);
            }
        }
    };
    public static final n0 TagName = new n0("TagName", 9) { // from class: org.jsoup.parser.n0.a
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            m0Var.f58877j.y(lVar.P0());
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.f58877j.y(n0.replacementStr);
                return;
            }
            if (cH0 != ' ') {
                if (cH0 == '/') {
                    m0Var.x(n0.SelfClosingStartTag);
                    return;
                }
                if (cH0 == '>') {
                    m0Var.r();
                    m0Var.x(n0.Data);
                    return;
                } else if (cH0 == 65535) {
                    m0Var.s(this);
                    m0Var.x(n0.Data);
                    return;
                } else if (cH0 != '\t' && cH0 != '\n' && cH0 != '\f' && cH0 != '\r') {
                    m0Var.f58877j.x(cH0);
                    return;
                }
            }
            m0Var.x(n0.BeforeAttributeName);
        }
    };
    public static final n0 RcdataLessthanSign = new n0("RcdataLessthanSign", 10) { // from class: org.jsoup.parser.n0.b
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (lVar.b2('/')) {
                m0Var.j();
                m0Var.a(n0.RCDATAEndTagOpen);
            } else if (!lVar.n2() || !lVar.f2() || m0Var.b() == null || lVar.d1(m0Var.c())) {
                m0Var.l('<');
                m0Var.x(n0.Rcdata);
            } else {
                m0Var.f58877j = m0Var.i(false).G(m0Var.b());
                m0Var.r();
                m0Var.x(n0.TagOpen);
            }
        }
    };
    public static final n0 RCDATAEndTagOpen = new n0("RCDATAEndTagOpen", 11) { // from class: org.jsoup.parser.n0.c
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (!lVar.f2()) {
                m0Var.m("</");
                m0Var.x(n0.Rcdata);
            } else {
                m0Var.i(false);
                m0Var.f58877j.x(lVar.R1());
                m0Var.f58873f.a(lVar.R1());
                m0Var.a(n0.RCDATAEndTagName);
            }
        }
    };
    public static final n0 RCDATAEndTagName = new n0("RCDATAEndTagName", 12) { // from class: org.jsoup.parser.n0.d
        {
            k kVar = null;
        }

        private void q(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            m0Var.m("</");
            m0Var.m(m0Var.f58873f.h());
            lVar.r2();
            m0Var.x(n0.Rcdata);
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (lVar.f2()) {
                String strP0 = lVar.P0();
                m0Var.f58877j.y(strP0);
                m0Var.f58873f.b(strP0);
                return;
            }
            char cH0 = lVar.h0();
            if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r' || cH0 == ' ') {
                if (m0Var.v()) {
                    m0Var.x(n0.BeforeAttributeName);
                    return;
                } else {
                    q(m0Var, lVar);
                    return;
                }
            }
            if (cH0 == '/') {
                if (m0Var.v()) {
                    m0Var.x(n0.SelfClosingStartTag);
                    return;
                } else {
                    q(m0Var, lVar);
                    return;
                }
            }
            if (cH0 != '>') {
                q(m0Var, lVar);
            } else if (!m0Var.v()) {
                q(m0Var, lVar);
            } else {
                m0Var.r();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 RawtextLessthanSign = new n0("RawtextLessthanSign", 13) { // from class: org.jsoup.parser.n0.e
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (lVar.b2('/')) {
                m0Var.j();
                m0Var.a(n0.RawtextEndTagOpen);
            } else {
                m0Var.l('<');
                m0Var.x(n0.Rawtext);
            }
        }
    };
    public static final n0 RawtextEndTagOpen = new n0("RawtextEndTagOpen", 14) { // from class: org.jsoup.parser.n0.f
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            n0.o(m0Var, lVar, n0.RawtextEndTagName, n0.Rawtext);
        }
    };
    public static final n0 RawtextEndTagName = new n0("RawtextEndTagName", 15) { // from class: org.jsoup.parser.n0.g
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            n0.l(m0Var, lVar, n0.Rawtext);
        }
    };
    public static final n0 ScriptDataLessthanSign = new n0("ScriptDataLessthanSign", 16) { // from class: org.jsoup.parser.n0.h
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == '!') {
                m0Var.m("<!");
                m0Var.x(n0.ScriptDataEscapeStart);
                return;
            }
            if (cH0 == '/') {
                m0Var.j();
                m0Var.x(n0.ScriptDataEndTagOpen);
            } else if (cH0 != 65535) {
                m0Var.l('<');
                lVar.r2();
                m0Var.x(n0.ScriptData);
            } else {
                m0Var.l('<');
                m0Var.s(this);
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 ScriptDataEndTagOpen = new n0("ScriptDataEndTagOpen", 17) { // from class: org.jsoup.parser.n0.i
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            n0.o(m0Var, lVar, n0.ScriptDataEndTagName, n0.ScriptData);
        }
    };
    public static final n0 ScriptDataEndTagName = new n0("ScriptDataEndTagName", 18) { // from class: org.jsoup.parser.n0.j
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            n0.l(m0Var, lVar, n0.ScriptData);
        }
    };
    public static final n0 ScriptDataEscapeStart = new n0("ScriptDataEscapeStart", 19) { // from class: org.jsoup.parser.n0.l
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (!lVar.b2('-')) {
                m0Var.x(n0.ScriptData);
            } else {
                m0Var.l('-');
                m0Var.a(n0.ScriptDataEscapeStartDash);
            }
        }
    };
    public static final n0 ScriptDataEscapeStartDash = new n0("ScriptDataEscapeStartDash", 20) { // from class: org.jsoup.parser.n0.m
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (!lVar.b2('-')) {
                m0Var.x(n0.ScriptData);
            } else {
                m0Var.l('-');
                m0Var.a(n0.ScriptDataEscapedDashDash);
            }
        }
    };
    public static final n0 ScriptDataEscaped = new n0("ScriptDataEscaped", 21) { // from class: org.jsoup.parser.n0.n
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (lVar.T1()) {
                m0Var.s(this);
                m0Var.x(n0.Data);
                return;
            }
            char cR1 = lVar.R1();
            if (cR1 == 0) {
                m0Var.u(this);
                lVar.I();
                m0Var.l(n0.replacementChar);
            } else if (cR1 == '-') {
                m0Var.l('-');
                m0Var.a(n0.ScriptDataEscapedDash);
            } else if (cR1 != '<') {
                m0Var.m(lVar.X0('-', '<', n0.nullChar));
            } else {
                m0Var.a(n0.ScriptDataEscapedLessthanSign);
            }
        }
    };
    public static final n0 ScriptDataEscapedDash = new n0("ScriptDataEscapedDash", 22) { // from class: org.jsoup.parser.n0.o
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (lVar.T1()) {
                m0Var.s(this);
                m0Var.x(n0.Data);
                return;
            }
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.l(n0.replacementChar);
                m0Var.x(n0.ScriptDataEscaped);
            } else if (cH0 == '-') {
                m0Var.l(cH0);
                m0Var.x(n0.ScriptDataEscapedDashDash);
            } else if (cH0 == '<') {
                m0Var.x(n0.ScriptDataEscapedLessthanSign);
            } else {
                m0Var.l(cH0);
                m0Var.x(n0.ScriptDataEscaped);
            }
        }
    };
    public static final n0 ScriptDataEscapedDashDash = new n0("ScriptDataEscapedDashDash", 23) { // from class: org.jsoup.parser.n0.p
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (lVar.T1()) {
                m0Var.s(this);
                m0Var.x(n0.Data);
                return;
            }
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.l(n0.replacementChar);
                m0Var.x(n0.ScriptDataEscaped);
            } else {
                if (cH0 == '-') {
                    m0Var.l(cH0);
                    return;
                }
                if (cH0 == '<') {
                    m0Var.x(n0.ScriptDataEscapedLessthanSign);
                } else if (cH0 != '>') {
                    m0Var.l(cH0);
                    m0Var.x(n0.ScriptDataEscaped);
                } else {
                    m0Var.l(cH0);
                    m0Var.x(n0.ScriptData);
                }
            }
        }
    };
    public static final n0 ScriptDataEscapedLessthanSign = new n0("ScriptDataEscapedLessthanSign", 24) { // from class: org.jsoup.parser.n0.q
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (lVar.f2()) {
                m0Var.j();
                m0Var.f58873f.a(lVar.R1());
                m0Var.l('<');
                m0Var.l(lVar.R1());
                m0Var.a(n0.ScriptDataDoubleEscapeStart);
                return;
            }
            if (lVar.b2('/')) {
                m0Var.j();
                m0Var.a(n0.ScriptDataEscapedEndTagOpen);
            } else {
                m0Var.l('<');
                m0Var.x(n0.ScriptDataEscaped);
            }
        }
    };
    public static final n0 ScriptDataEscapedEndTagOpen = new n0("ScriptDataEscapedEndTagOpen", 25) { // from class: org.jsoup.parser.n0.r
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (!lVar.f2()) {
                m0Var.m("</");
                m0Var.x(n0.ScriptDataEscaped);
            } else {
                m0Var.i(false);
                m0Var.f58877j.x(lVar.R1());
                m0Var.f58873f.a(lVar.R1());
                m0Var.a(n0.ScriptDataEscapedEndTagName);
            }
        }
    };
    public static final n0 ScriptDataEscapedEndTagName = new n0("ScriptDataEscapedEndTagName", 26) { // from class: org.jsoup.parser.n0.s
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            n0.l(m0Var, lVar, n0.ScriptDataEscaped);
        }
    };
    public static final n0 ScriptDataDoubleEscapeStart = new n0("ScriptDataDoubleEscapeStart", 27) { // from class: org.jsoup.parser.n0.t
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            n0.k(m0Var, lVar, n0.ScriptDataDoubleEscaped, n0.ScriptDataEscaped);
        }
    };
    public static final n0 ScriptDataDoubleEscaped = new n0("ScriptDataDoubleEscaped", 28) { // from class: org.jsoup.parser.n0.u
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cR1 = lVar.R1();
            if (cR1 == 0) {
                m0Var.u(this);
                lVar.I();
                m0Var.l(n0.replacementChar);
            } else if (cR1 == '-') {
                m0Var.l(cR1);
                m0Var.a(n0.ScriptDataDoubleEscapedDash);
            } else if (cR1 == '<') {
                m0Var.l(cR1);
                m0Var.a(n0.ScriptDataDoubleEscapedLessthanSign);
            } else if (cR1 != 65535) {
                m0Var.m(lVar.X0('-', '<', n0.nullChar));
            } else {
                m0Var.s(this);
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 ScriptDataDoubleEscapedDash = new n0("ScriptDataDoubleEscapedDash", 29) { // from class: org.jsoup.parser.n0.w
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.l(n0.replacementChar);
                m0Var.x(n0.ScriptDataDoubleEscaped);
            } else if (cH0 == '-') {
                m0Var.l(cH0);
                m0Var.x(n0.ScriptDataDoubleEscapedDashDash);
            } else if (cH0 == '<') {
                m0Var.l(cH0);
                m0Var.x(n0.ScriptDataDoubleEscapedLessthanSign);
            } else if (cH0 != 65535) {
                m0Var.l(cH0);
                m0Var.x(n0.ScriptDataDoubleEscaped);
            } else {
                m0Var.s(this);
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 ScriptDataDoubleEscapedDashDash = new n0("ScriptDataDoubleEscapedDashDash", 30) { // from class: org.jsoup.parser.n0.x
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.l(n0.replacementChar);
                m0Var.x(n0.ScriptDataDoubleEscaped);
                return;
            }
            if (cH0 == '-') {
                m0Var.l(cH0);
                return;
            }
            if (cH0 == '<') {
                m0Var.l(cH0);
                m0Var.x(n0.ScriptDataDoubleEscapedLessthanSign);
            } else if (cH0 == '>') {
                m0Var.l(cH0);
                m0Var.x(n0.ScriptData);
            } else if (cH0 != 65535) {
                m0Var.l(cH0);
                m0Var.x(n0.ScriptDataDoubleEscaped);
            } else {
                m0Var.s(this);
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 ScriptDataDoubleEscapedLessthanSign = new n0("ScriptDataDoubleEscapedLessthanSign", 31) { // from class: org.jsoup.parser.n0.y
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (!lVar.b2('/')) {
                m0Var.x(n0.ScriptDataDoubleEscaped);
                return;
            }
            m0Var.l('/');
            m0Var.j();
            m0Var.a(n0.ScriptDataDoubleEscapeEnd);
        }
    };
    public static final n0 ScriptDataDoubleEscapeEnd = new n0("ScriptDataDoubleEscapeEnd", 32) { // from class: org.jsoup.parser.n0.z
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            n0.k(m0Var, lVar, n0.ScriptDataEscaped, n0.ScriptDataDoubleEscaped);
        }
    };
    public static final n0 BeforeAttributeName = new n0("BeforeAttributeName", 33) { // from class: org.jsoup.parser.n0.a0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                lVar.r2();
                m0Var.u(this);
                m0Var.f58877j.H();
                m0Var.x(n0.AttributeName);
                return;
            }
            if (cH0 != ' ') {
                if (cH0 != '\"' && cH0 != '\'') {
                    if (cH0 == '/') {
                        m0Var.x(n0.SelfClosingStartTag);
                        return;
                    }
                    if (cH0 == 65535) {
                        m0Var.s(this);
                        m0Var.x(n0.Data);
                        return;
                    }
                    if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r') {
                        return;
                    }
                    switch (cH0) {
                        case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                            m0Var.r();
                            m0Var.x(n0.Data);
                            return;
                        case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                            if (m0Var.f58877j instanceof i0.k) {
                                return;
                            }
                            break;
                    }
                    m0Var.f58877j.H();
                    lVar.r2();
                    m0Var.x(n0.AttributeName);
                    return;
                }
                m0Var.u(this);
                m0Var.f58877j.H();
                m0Var.f58877j.s(cH0, lVar.k2() - 1, lVar.k2());
                m0Var.x(n0.AttributeName);
            }
        }
    };
    public static final n0 AttributeName = new n0("AttributeName", 34) { // from class: org.jsoup.parser.n0.b0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            int iK2 = lVar.k2();
            m0Var.f58877j.t(lVar.b1(n0.attributeNameCharsSorted), iK2, lVar.k2());
            int iK22 = lVar.k2();
            char cH0 = lVar.h0();
            if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r' || cH0 == ' ') {
                m0Var.x(n0.AfterAttributeName);
                return;
            }
            if (cH0 != '\"' && cH0 != '\'') {
                if (cH0 == '/') {
                    m0Var.x(n0.SelfClosingStartTag);
                    return;
                }
                if (cH0 == 65535) {
                    m0Var.s(this);
                    m0Var.x(n0.Data);
                    return;
                }
                switch (cH0) {
                    case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                        m0Var.x(n0.BeforeAttributeValue);
                        return;
                    case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                        m0Var.r();
                        m0Var.x(n0.Data);
                        return;
                    case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                        if (m0Var.f58874g == f.a.EnumC0907a.xml && (m0Var.f58877j instanceof i0.k)) {
                            m0Var.x(n0.AfterAttributeName);
                            return;
                        }
                        break;
                }
                m0Var.f58877j.s(cH0, iK22, lVar.k2());
                return;
            }
            m0Var.u(this);
            m0Var.f58877j.s(cH0, iK22, lVar.k2());
        }
    };
    public static final n0 AfterAttributeName = new n0("AfterAttributeName", 35) { // from class: org.jsoup.parser.n0.c0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58877j.s(n0.replacementChar, lVar.k2() - 1, lVar.k2());
                m0Var.x(n0.AttributeName);
                return;
            }
            if (cH0 != ' ') {
                if (cH0 != '\"' && cH0 != '\'') {
                    if (cH0 == '/') {
                        m0Var.x(n0.SelfClosingStartTag);
                        return;
                    }
                    if (cH0 == 65535) {
                        m0Var.s(this);
                        m0Var.x(n0.Data);
                        return;
                    }
                    if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r') {
                        return;
                    }
                    switch (cH0) {
                        case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                            break;
                        case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                            m0Var.x(n0.BeforeAttributeValue);
                            break;
                        case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                            m0Var.r();
                            m0Var.x(n0.Data);
                            break;
                        default:
                            m0Var.f58877j.H();
                            lVar.r2();
                            m0Var.x(n0.AttributeName);
                            break;
                    }
                    return;
                }
                m0Var.u(this);
                m0Var.f58877j.H();
                m0Var.f58877j.s(cH0, lVar.k2() - 1, lVar.k2());
                m0Var.x(n0.AttributeName);
            }
        }
    };
    public static final n0 BeforeAttributeValue = new n0("BeforeAttributeValue", 36) { // from class: org.jsoup.parser.n0.d0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58877j.u(n0.replacementChar, lVar.k2() - 1, lVar.k2());
                m0Var.x(n0.AttributeValue_unquoted);
                return;
            }
            if (cH0 != ' ') {
                if (cH0 == '\"') {
                    m0Var.x(n0.AttributeValue_doubleQuoted);
                    return;
                }
                if (cH0 != '`') {
                    if (cH0 == 65535) {
                        m0Var.s(this);
                        m0Var.r();
                        m0Var.x(n0.Data);
                        return;
                    }
                    if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r') {
                        return;
                    }
                    if (cH0 == '&') {
                        lVar.r2();
                        m0Var.x(n0.AttributeValue_unquoted);
                        return;
                    }
                    if (cH0 == '\'') {
                        m0Var.x(n0.AttributeValue_singleQuoted);
                        return;
                    }
                    switch (cH0) {
                        case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                        case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                            break;
                        case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                            m0Var.u(this);
                            m0Var.r();
                            m0Var.x(n0.Data);
                            break;
                        default:
                            lVar.r2();
                            m0Var.x(n0.AttributeValue_unquoted);
                            break;
                    }
                    return;
                }
                m0Var.u(this);
                m0Var.f58877j.u(cH0, lVar.k2() - 1, lVar.k2());
                m0Var.x(n0.AttributeValue_unquoted);
            }
        }
    };
    public static final n0 AttributeValue_doubleQuoted = new n0("AttributeValue_doubleQuoted", 37) { // from class: org.jsoup.parser.n0.e0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            int iK2 = lVar.k2();
            String strI0 = lVar.i0(false);
            if (strI0.length() > 0) {
                m0Var.f58877j.v(strI0, iK2, lVar.k2());
            } else {
                m0Var.f58877j.L();
            }
            int iK22 = lVar.k2();
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58877j.u(n0.replacementChar, iK22, lVar.k2());
                return;
            }
            if (cH0 == '\"') {
                m0Var.x(n0.AfterAttributeValue_quoted);
                return;
            }
            if (cH0 != '&') {
                if (cH0 != 65535) {
                    m0Var.f58877j.u(cH0, iK22, lVar.k2());
                    return;
                } else {
                    m0Var.s(this);
                    m0Var.x(n0.Data);
                    return;
                }
            }
            int[] iArrE = m0Var.e('\"', true);
            if (iArrE != null) {
                m0Var.f58877j.w(iArrE, iK22, lVar.k2());
            } else {
                m0Var.f58877j.u('&', iK22, lVar.k2());
            }
        }
    };
    public static final n0 AttributeValue_singleQuoted = new n0("AttributeValue_singleQuoted", 38) { // from class: org.jsoup.parser.n0.f0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            int iK2 = lVar.k2();
            String strI0 = lVar.i0(true);
            if (strI0.length() > 0) {
                m0Var.f58877j.v(strI0, iK2, lVar.k2());
            } else {
                m0Var.f58877j.L();
            }
            int iK22 = lVar.k2();
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58877j.u(n0.replacementChar, iK22, lVar.k2());
                return;
            }
            if (cH0 == 65535) {
                m0Var.s(this);
                m0Var.x(n0.Data);
                return;
            }
            if (cH0 != '&') {
                if (cH0 != '\'') {
                    m0Var.f58877j.u(cH0, iK22, lVar.k2());
                    return;
                } else {
                    m0Var.x(n0.AfterAttributeValue_quoted);
                    return;
                }
            }
            int[] iArrE = m0Var.e('\'', true);
            if (iArrE != null) {
                m0Var.f58877j.w(iArrE, iK22, lVar.k2());
            } else {
                m0Var.f58877j.u('&', iK22, lVar.k2());
            }
        }
    };
    public static final n0 AttributeValue_unquoted = new n0("AttributeValue_unquoted", 39) { // from class: org.jsoup.parser.n0.h0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            int iK2 = lVar.k2();
            String strB1 = lVar.b1(n0.attributeValueUnquoted);
            if (strB1.length() > 0) {
                m0Var.f58877j.v(strB1, iK2, lVar.k2());
            }
            int iK22 = lVar.k2();
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58877j.u(n0.replacementChar, iK22, lVar.k2());
                return;
            }
            if (cH0 != ' ') {
                if (cH0 != '\"' && cH0 != '`') {
                    if (cH0 == 65535) {
                        m0Var.s(this);
                        m0Var.x(n0.Data);
                        return;
                    }
                    if (cH0 != '\t' && cH0 != '\n' && cH0 != '\f' && cH0 != '\r') {
                        if (cH0 == '&') {
                            int[] iArrE = m0Var.e('>', true);
                            if (iArrE != null) {
                                m0Var.f58877j.w(iArrE, iK22, lVar.k2());
                                return;
                            } else {
                                m0Var.f58877j.u('&', iK22, lVar.k2());
                                return;
                            }
                        }
                        if (cH0 != '\'') {
                            switch (cH0) {
                                case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                                case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                                    break;
                                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                                    m0Var.r();
                                    m0Var.x(n0.Data);
                                    break;
                                default:
                                    m0Var.f58877j.u(cH0, iK22, lVar.k2());
                                    break;
                            }
                            return;
                        }
                    }
                }
                m0Var.u(this);
                m0Var.f58877j.u(cH0, iK22, lVar.k2());
                return;
            }
            m0Var.x(n0.BeforeAttributeName);
        }
    };
    public static final n0 AfterAttributeValue_quoted = new n0("AfterAttributeValue_quoted", 40) { // from class: org.jsoup.parser.n0.i0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r' || cH0 == ' ') {
                m0Var.x(n0.BeforeAttributeName);
                return;
            }
            if (cH0 == '/') {
                m0Var.x(n0.SelfClosingStartTag);
                return;
            }
            if (cH0 == 65535) {
                m0Var.s(this);
                m0Var.x(n0.Data);
            } else if (cH0 == '>') {
                m0Var.r();
                m0Var.x(n0.Data);
            } else {
                if (cH0 == '?' && (m0Var.f58877j instanceof i0.k)) {
                    return;
                }
                lVar.r2();
                m0Var.u(this);
                m0Var.x(n0.BeforeAttributeName);
            }
        }
    };
    public static final n0 SelfClosingStartTag = new n0("SelfClosingStartTag", 41) { // from class: org.jsoup.parser.n0.j0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == '>') {
                m0Var.f58877j.f58821f = true;
                m0Var.r();
                m0Var.x(n0.Data);
            } else if (cH0 == 65535) {
                m0Var.s(this);
                m0Var.x(n0.Data);
            } else {
                lVar.r2();
                m0Var.u(this);
                m0Var.x(n0.BeforeAttributeName);
            }
        }
    };
    public static final n0 BogusComment = new n0("BogusComment", 42) { // from class: org.jsoup.parser.n0.k0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            m0Var.f58880m.t(lVar.T0('>'));
            char cR1 = lVar.R1();
            if (cR1 == '>' || cR1 == 65535) {
                lVar.h0();
                m0Var.p();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 MarkupDeclarationOpen = new n0("MarkupDeclarationOpen", 43) { // from class: org.jsoup.parser.n0.l0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (lVar.Z1("--")) {
                m0Var.g();
                m0Var.x(n0.CommentStart);
                return;
            }
            if (lVar.a2("DOCTYPE")) {
                m0Var.x(n0.Doctype);
                return;
            }
            if (lVar.Z1("[CDATA[")) {
                m0Var.j();
                m0Var.x(n0.CdataSection);
            } else if (m0Var.f58874g == f.a.EnumC0907a.xml && lVar.f2()) {
                m0Var.k(true);
                m0Var.x(n0.TagName);
            } else {
                m0Var.u(this);
                m0Var.f();
                m0Var.x(n0.BogusComment);
            }
        }
    };
    public static final n0 MarkupProcessingOpen = new n0("MarkupProcessingOpen", 44) { // from class: org.jsoup.parser.n0.m0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (lVar.f2()) {
                m0Var.k(false);
                m0Var.x(n0.TagName);
            } else {
                m0Var.u(this);
                m0Var.f();
                m0Var.f58880m.s('?');
                m0Var.x(n0.BogusComment);
            }
        }
    };
    public static final n0 CommentStart = new n0("CommentStart", 45) { // from class: org.jsoup.parser.n0.n0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58880m.s(n0.replacementChar);
                m0Var.x(n0.Comment);
                return;
            }
            if (cH0 == '-') {
                m0Var.x(n0.CommentStartDash);
                return;
            }
            if (cH0 == '>') {
                m0Var.u(this);
                m0Var.p();
                m0Var.x(n0.Data);
            } else if (cH0 != 65535) {
                lVar.r2();
                m0Var.x(n0.Comment);
            } else {
                m0Var.s(this);
                m0Var.p();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 CommentStartDash = new n0("CommentStartDash", 46) { // from class: org.jsoup.parser.n0.o0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58880m.s(n0.replacementChar);
                m0Var.x(n0.Comment);
                return;
            }
            if (cH0 == '-') {
                m0Var.x(n0.CommentEnd);
                return;
            }
            if (cH0 == '>') {
                m0Var.u(this);
                m0Var.p();
                m0Var.x(n0.Data);
            } else if (cH0 != 65535) {
                m0Var.f58880m.s(cH0);
                m0Var.x(n0.Comment);
            } else {
                m0Var.s(this);
                m0Var.p();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 Comment = new n0("Comment", 47) { // from class: org.jsoup.parser.n0.p0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cR1 = lVar.R1();
            if (cR1 == 0) {
                m0Var.u(this);
                lVar.I();
                m0Var.f58880m.s(n0.replacementChar);
            } else if (cR1 == '-') {
                m0Var.a(n0.CommentEndDash);
            } else {
                if (cR1 != 65535) {
                    m0Var.f58880m.t(lVar.X0('-', n0.nullChar));
                    return;
                }
                m0Var.s(this);
                m0Var.p();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 CommentEndDash = new n0("CommentEndDash", 48) { // from class: org.jsoup.parser.n0.q0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58880m.s('-').s(n0.replacementChar);
                m0Var.x(n0.Comment);
            } else {
                if (cH0 == '-') {
                    m0Var.x(n0.CommentEnd);
                    return;
                }
                if (cH0 != 65535) {
                    m0Var.f58880m.s('-').s(cH0);
                    m0Var.x(n0.Comment);
                } else {
                    m0Var.s(this);
                    m0Var.p();
                    m0Var.x(n0.Data);
                }
            }
        }
    };
    public static final n0 CommentEnd = new n0("CommentEnd", 49) { // from class: org.jsoup.parser.n0.s0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58880m.t("--").s(n0.replacementChar);
                m0Var.x(n0.Comment);
                return;
            }
            if (cH0 == '!') {
                m0Var.x(n0.CommentEndBang);
                return;
            }
            if (cH0 == '-') {
                m0Var.f58880m.s('-');
                return;
            }
            if (cH0 == '>') {
                m0Var.p();
                m0Var.x(n0.Data);
            } else if (cH0 != 65535) {
                m0Var.f58880m.t("--").s(cH0);
                m0Var.x(n0.Comment);
            } else {
                m0Var.s(this);
                m0Var.p();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 CommentEndBang = new n0("CommentEndBang", 50) { // from class: org.jsoup.parser.n0.t0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58880m.t("--!").s(n0.replacementChar);
                m0Var.x(n0.Comment);
                return;
            }
            if (cH0 == '-') {
                m0Var.f58880m.t("--!");
                m0Var.x(n0.CommentEndDash);
                return;
            }
            if (cH0 == '>') {
                m0Var.p();
                m0Var.x(n0.Data);
            } else if (cH0 != 65535) {
                m0Var.f58880m.t("--!").s(cH0);
                m0Var.x(n0.Comment);
            } else {
                m0Var.s(this);
                m0Var.p();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 Doctype = new n0("Doctype", 51) { // from class: org.jsoup.parser.n0.u0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r' || cH0 == ' ') {
                m0Var.x(n0.BeforeDoctypeName);
                return;
            }
            if (cH0 != '>') {
                if (cH0 != 65535) {
                    m0Var.u(this);
                    m0Var.x(n0.BeforeDoctypeName);
                    return;
                }
                m0Var.s(this);
            }
            m0Var.u(this);
            m0Var.h();
            m0Var.f58879l.f58818h = true;
            m0Var.q();
            m0Var.x(n0.Data);
        }
    };
    public static final n0 BeforeDoctypeName = new n0("BeforeDoctypeName", 52) { // from class: org.jsoup.parser.n0.v0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (lVar.f2()) {
                m0Var.h();
                m0Var.x(n0.DoctypeName);
                return;
            }
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.h();
                m0Var.f58879l.f58814d.a(n0.replacementChar);
                m0Var.x(n0.DoctypeName);
                return;
            }
            if (cH0 != ' ') {
                if (cH0 == 65535) {
                    m0Var.s(this);
                    m0Var.h();
                    m0Var.f58879l.f58818h = true;
                    m0Var.q();
                    m0Var.x(n0.Data);
                    return;
                }
                if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r') {
                    return;
                }
                m0Var.h();
                m0Var.f58879l.f58814d.a(cH0);
                m0Var.x(n0.DoctypeName);
            }
        }
    };
    public static final n0 DoctypeName = new n0("DoctypeName", 53) { // from class: org.jsoup.parser.n0.w0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (lVar.f2()) {
                m0Var.f58879l.f58814d.b(lVar.r0());
                return;
            }
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58879l.f58814d.a(n0.replacementChar);
                return;
            }
            if (cH0 != ' ') {
                if (cH0 == '>') {
                    m0Var.q();
                    m0Var.x(n0.Data);
                    return;
                }
                if (cH0 == 65535) {
                    m0Var.s(this);
                    m0Var.f58879l.f58818h = true;
                    m0Var.q();
                    m0Var.x(n0.Data);
                    return;
                }
                if (cH0 != '\t' && cH0 != '\n' && cH0 != '\f' && cH0 != '\r') {
                    m0Var.f58879l.f58814d.a(cH0);
                    return;
                }
            }
            m0Var.x(n0.AfterDoctypeName);
        }
    };
    public static final n0 AfterDoctypeName = new n0("AfterDoctypeName", 54) { // from class: org.jsoup.parser.n0.x0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            if (lVar.T1()) {
                m0Var.s(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
                return;
            }
            if (lVar.d2('\t', '\n', '\r', '\f', ' ')) {
                lVar.I();
                return;
            }
            if (lVar.b2('>')) {
                m0Var.q();
                m0Var.a(n0.Data);
                return;
            }
            if (lVar.a2("PUBLIC")) {
                m0Var.f58879l.f58815e = "PUBLIC";
                m0Var.x(n0.AfterDoctypePublicKeyword);
            } else if (lVar.a2("SYSTEM")) {
                m0Var.f58879l.f58815e = "SYSTEM";
                m0Var.x(n0.AfterDoctypeSystemKeyword);
            } else {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.a(n0.BogusDoctype);
            }
        }
    };
    public static final n0 AfterDoctypePublicKeyword = new n0("AfterDoctypePublicKeyword", 55) { // from class: org.jsoup.parser.n0.y0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r' || cH0 == ' ') {
                m0Var.x(n0.BeforeDoctypePublicIdentifier);
                return;
            }
            if (cH0 == '\"') {
                m0Var.u(this);
                m0Var.x(n0.DoctypePublicIdentifier_doubleQuoted);
                return;
            }
            if (cH0 == '\'') {
                m0Var.u(this);
                m0Var.x(n0.DoctypePublicIdentifier_singleQuoted);
                return;
            }
            if (cH0 == '>') {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
                return;
            }
            if (cH0 != 65535) {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.x(n0.BogusDoctype);
            } else {
                m0Var.s(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 BeforeDoctypePublicIdentifier = new n0("BeforeDoctypePublicIdentifier", 56) { // from class: org.jsoup.parser.n0.z0
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r' || cH0 == ' ') {
                return;
            }
            if (cH0 == '\"') {
                m0Var.x(n0.DoctypePublicIdentifier_doubleQuoted);
                return;
            }
            if (cH0 == '\'') {
                m0Var.x(n0.DoctypePublicIdentifier_singleQuoted);
                return;
            }
            if (cH0 == '>') {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
                return;
            }
            if (cH0 != 65535) {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.x(n0.BogusDoctype);
            } else {
                m0Var.s(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 DoctypePublicIdentifier_doubleQuoted = new n0("DoctypePublicIdentifier_doubleQuoted", 57) { // from class: org.jsoup.parser.n0.a1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58879l.f58816f.a(n0.replacementChar);
                return;
            }
            if (cH0 == '\"') {
                m0Var.x(n0.AfterDoctypePublicIdentifier);
                return;
            }
            if (cH0 == '>') {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
                return;
            }
            if (cH0 != 65535) {
                m0Var.f58879l.f58816f.a(cH0);
                return;
            }
            m0Var.s(this);
            m0Var.f58879l.f58818h = true;
            m0Var.q();
            m0Var.x(n0.Data);
        }
    };
    public static final n0 DoctypePublicIdentifier_singleQuoted = new n0("DoctypePublicIdentifier_singleQuoted", 58) { // from class: org.jsoup.parser.n0.b1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58879l.f58816f.a(n0.replacementChar);
                return;
            }
            if (cH0 == '\'') {
                m0Var.x(n0.AfterDoctypePublicIdentifier);
                return;
            }
            if (cH0 == '>') {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
                return;
            }
            if (cH0 != 65535) {
                m0Var.f58879l.f58816f.a(cH0);
                return;
            }
            m0Var.s(this);
            m0Var.f58879l.f58818h = true;
            m0Var.q();
            m0Var.x(n0.Data);
        }
    };
    public static final n0 AfterDoctypePublicIdentifier = new n0("AfterDoctypePublicIdentifier", 59) { // from class: org.jsoup.parser.n0.d1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r' || cH0 == ' ') {
                m0Var.x(n0.BetweenDoctypePublicAndSystemIdentifiers);
                return;
            }
            if (cH0 == '\"') {
                m0Var.u(this);
                m0Var.x(n0.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cH0 == '\'') {
                m0Var.u(this);
                m0Var.x(n0.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cH0 == '>') {
                m0Var.q();
                m0Var.x(n0.Data);
            } else if (cH0 != 65535) {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.x(n0.BogusDoctype);
            } else {
                m0Var.s(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 BetweenDoctypePublicAndSystemIdentifiers = new n0("BetweenDoctypePublicAndSystemIdentifiers", 60) { // from class: org.jsoup.parser.n0.e1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r' || cH0 == ' ') {
                return;
            }
            if (cH0 == '\"') {
                m0Var.u(this);
                m0Var.x(n0.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cH0 == '\'') {
                m0Var.u(this);
                m0Var.x(n0.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cH0 == '>') {
                m0Var.q();
                m0Var.x(n0.Data);
            } else if (cH0 != 65535) {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.x(n0.BogusDoctype);
            } else {
                m0Var.s(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 AfterDoctypeSystemKeyword = new n0("AfterDoctypeSystemKeyword", 61) { // from class: org.jsoup.parser.n0.f1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r' || cH0 == ' ') {
                m0Var.x(n0.BeforeDoctypeSystemIdentifier);
                return;
            }
            if (cH0 == '\"') {
                m0Var.u(this);
                m0Var.x(n0.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cH0 == '\'') {
                m0Var.u(this);
                m0Var.x(n0.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cH0 == '>') {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
                return;
            }
            if (cH0 != 65535) {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
            } else {
                m0Var.s(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 BeforeDoctypeSystemIdentifier = new n0("BeforeDoctypeSystemIdentifier", 62) { // from class: org.jsoup.parser.n0.g1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r' || cH0 == ' ') {
                return;
            }
            if (cH0 == '\"') {
                m0Var.x(n0.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cH0 == '\'') {
                m0Var.x(n0.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cH0 == '>') {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
                return;
            }
            if (cH0 != 65535) {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.x(n0.BogusDoctype);
            } else {
                m0Var.s(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 DoctypeSystemIdentifier_doubleQuoted = new n0("DoctypeSystemIdentifier_doubleQuoted", 63) { // from class: org.jsoup.parser.n0.h1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58879l.f58817g.a(n0.replacementChar);
                return;
            }
            if (cH0 == '\"') {
                m0Var.x(n0.AfterDoctypeSystemIdentifier);
                return;
            }
            if (cH0 == '>') {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
                return;
            }
            if (cH0 != 65535) {
                m0Var.f58879l.f58817g.a(cH0);
                return;
            }
            m0Var.s(this);
            m0Var.f58879l.f58818h = true;
            m0Var.q();
            m0Var.x(n0.Data);
        }
    };
    public static final n0 DoctypeSystemIdentifier_singleQuoted = new n0("DoctypeSystemIdentifier_singleQuoted", 64) { // from class: org.jsoup.parser.n0.i1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == 0) {
                m0Var.u(this);
                m0Var.f58879l.f58817g.a(n0.replacementChar);
                return;
            }
            if (cH0 == '\'') {
                m0Var.x(n0.AfterDoctypeSystemIdentifier);
                return;
            }
            if (cH0 == '>') {
                m0Var.u(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
                return;
            }
            if (cH0 != 65535) {
                m0Var.f58879l.f58817g.a(cH0);
                return;
            }
            m0Var.s(this);
            m0Var.f58879l.f58818h = true;
            m0Var.q();
            m0Var.x(n0.Data);
        }
    };
    public static final n0 AfterDoctypeSystemIdentifier = new n0("AfterDoctypeSystemIdentifier", 65) { // from class: org.jsoup.parser.n0.j1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r' || cH0 == ' ') {
                return;
            }
            if (cH0 == '>') {
                m0Var.q();
                m0Var.x(n0.Data);
            } else if (cH0 != 65535) {
                m0Var.u(this);
                m0Var.x(n0.BogusDoctype);
            } else {
                m0Var.s(this);
                m0Var.f58879l.f58818h = true;
                m0Var.q();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 BogusDoctype = new n0("BogusDoctype", 66) { // from class: org.jsoup.parser.n0.k1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cH0 = lVar.h0();
            if (cH0 == '>') {
                m0Var.q();
                m0Var.x(n0.Data);
            } else {
                if (cH0 != 65535) {
                    return;
                }
                m0Var.q();
                m0Var.x(n0.Data);
            }
        }
    };
    public static final n0 CdataSection = new n0("CdataSection", 67) { // from class: org.jsoup.parser.n0.l1
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            m0Var.f58873f.b(lVar.W0("]]>"));
            if (lVar.Z1("]]>") || lVar.T1()) {
                m0Var.n(new i0.b(m0Var.f58873f.h()));
                m0Var.x(n0.Data);
            }
        }
    };
    private static final /* synthetic */ n0[] $VALUES = a();
    static final char[] attributeNameCharsSorted = {'\t', '\n', '\f', '\r', ' ', '\"', '\'', '/', '<', '=', '>', '?'};
    static final char nullChar = 0;
    static final char[] attributeValueUnquoted = {nullChar, '\t', '\n', '\f', '\r', ' ', '\"', '&', '\'', '<', '=', '>', '`'};
    private static final char replacementChar = 65533;
    private static final String replacementStr = String.valueOf(replacementChar);

    /* JADX INFO: compiled from: TokeniserState.java */
    enum k extends n0 {
        k(String str, int i11) {
            super(str, i11, null);
        }

        @Override // org.jsoup.parser.n0
        void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar) {
            char cR1 = lVar.R1();
            if (cR1 == 0) {
                m0Var.u(this);
                m0Var.l(lVar.h0());
            } else {
                if (cR1 == '&') {
                    m0Var.a(n0.CharacterReferenceInData);
                    return;
                }
                if (cR1 == '<') {
                    m0Var.a(n0.TagOpen);
                } else if (cR1 != 65535) {
                    m0Var.m(lVar.n0());
                } else {
                    m0Var.n(new i0.f());
                }
            }
        }
    }

    private n0(String str, int i11) {
    }

    private static /* synthetic */ n0[] a() {
        return new n0[]{Data, CharacterReferenceInData, Rcdata, CharacterReferenceInRcdata, Rawtext, ScriptData, PLAINTEXT, TagOpen, EndTagOpen, TagName, RcdataLessthanSign, RCDATAEndTagOpen, RCDATAEndTagName, RawtextLessthanSign, RawtextEndTagOpen, RawtextEndTagName, ScriptDataLessthanSign, ScriptDataEndTagOpen, ScriptDataEndTagName, ScriptDataEscapeStart, ScriptDataEscapeStartDash, ScriptDataEscaped, ScriptDataEscapedDash, ScriptDataEscapedDashDash, ScriptDataEscapedLessthanSign, ScriptDataEscapedEndTagOpen, ScriptDataEscapedEndTagName, ScriptDataDoubleEscapeStart, ScriptDataDoubleEscaped, ScriptDataDoubleEscapedDash, ScriptDataDoubleEscapedDashDash, ScriptDataDoubleEscapedLessthanSign, ScriptDataDoubleEscapeEnd, BeforeAttributeName, AttributeName, AfterAttributeName, BeforeAttributeValue, AttributeValue_doubleQuoted, AttributeValue_singleQuoted, AttributeValue_unquoted, AfterAttributeValue_quoted, SelfClosingStartTag, BogusComment, MarkupDeclarationOpen, MarkupProcessingOpen, CommentStart, CommentStartDash, Comment, CommentEndDash, CommentEnd, CommentEndBang, Doctype, BeforeDoctypeName, DoctypeName, AfterDoctypeName, AfterDoctypePublicKeyword, BeforeDoctypePublicIdentifier, DoctypePublicIdentifier_doubleQuoted, DoctypePublicIdentifier_singleQuoted, AfterDoctypePublicIdentifier, BetweenDoctypePublicAndSystemIdentifiers, AfterDoctypeSystemKeyword, BeforeDoctypeSystemIdentifier, DoctypeSystemIdentifier_doubleQuoted, DoctypeSystemIdentifier_singleQuoted, AfterDoctypeSystemIdentifier, BogusDoctype, CdataSection};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar, n0 n0Var, n0 n0Var2) {
        if (lVar.f2()) {
            String strR0 = lVar.r0();
            m0Var.f58873f.b(strR0);
            m0Var.m(strR0);
            return;
        }
        char cH0 = lVar.h0();
        if (cH0 != '\t' && cH0 != '\n' && cH0 != '\f' && cH0 != '\r' && cH0 != ' ' && cH0 != '/' && cH0 != '>') {
            lVar.r2();
            m0Var.x(n0Var2);
        } else {
            if (m0Var.f58873f.h().equals("script")) {
                m0Var.x(n0Var);
            } else {
                m0Var.x(n0Var2);
            }
            m0Var.l(cH0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar, n0 n0Var) {
        if (lVar.f2()) {
            String strP0 = lVar.P0();
            m0Var.f58877j.y(strP0);
            m0Var.f58873f.b(strP0);
            return;
        }
        if (m0Var.v() && !lVar.T1()) {
            char cH0 = lVar.h0();
            if (cH0 == '\t' || cH0 == '\n' || cH0 == '\f' || cH0 == '\r' || cH0 == ' ') {
                m0Var.x(BeforeAttributeName);
                return;
            }
            if (cH0 == '/') {
                m0Var.x(SelfClosingStartTag);
                return;
            } else {
                if (cH0 == '>') {
                    m0Var.r();
                    m0Var.x(Data);
                    return;
                }
                m0Var.f58873f.a(cH0);
            }
        }
        m0Var.m("</");
        m0Var.m(m0Var.f58873f.h());
        m0Var.x(n0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(org.jsoup.parser.m0 m0Var, n0 n0Var) {
        int[] iArrE = m0Var.e(null, false);
        if (iArrE == null) {
            m0Var.l('&');
        } else {
            m0Var.o(iArrE);
        }
        m0Var.x(n0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar, n0 n0Var, n0 n0Var2) {
        if (lVar.f2()) {
            m0Var.i(false);
            m0Var.x(n0Var);
        } else {
            m0Var.m("</");
            m0Var.x(n0Var2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar, n0 n0Var, n0 n0Var2) {
        char cR1 = lVar.R1();
        if (cR1 == 0) {
            m0Var.u(n0Var);
            lVar.I();
            m0Var.l(replacementChar);
        } else if (cR1 == '<') {
            m0Var.a(n0Var2);
        } else if (cR1 != 65535) {
            m0Var.m(lVar.D0());
        } else {
            m0Var.n(new i0.f());
        }
    }

    public static n0 valueOf(String str) {
        return (n0) Enum.valueOf(n0.class, str);
    }

    public static n0[] values() {
        return (n0[]) $VALUES.clone();
    }

    abstract void m(org.jsoup.parser.m0 m0Var, org.jsoup.parser.l lVar);

    /* synthetic */ n0(String str, int i11, k kVar) {
        this(str, i11);
    }
}
