package com.amazon.c.a.a;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ReflectionToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18069a = String.format("A valid instance of %s is required to have at least one non-blank ID, either developerId or certificateId, and at least one non-blank name, either developerName or commonName.", e.class.getSimpleName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f18070b = String.format("A valid instance of %s is required to have a certificate ID.", e.class.getSimpleName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f18071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f18072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f18073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f18074f;

    public static String a() {
        return f18069a;
    }

    public static String b() {
        return f18070b;
    }

    public boolean c() {
        return (StringUtils.isBlank(e()) || StringUtils.isBlank(f())) ? false : true;
    }

    public boolean d() {
        return !StringUtils.isBlank(e());
    }

    public String e() {
        return StringUtils.isBlank(this.f18073e) ? this.f18071c : this.f18073e;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return new EqualsBuilder().append(this.f18073e, eVar.f18073e).append(this.f18074f, eVar.f18074f).append(this.f18071c, eVar.f18071c).append(this.f18072d, eVar.f18072d).isEquals();
    }

    public String f() {
        return StringUtils.isBlank(this.f18074f) ? this.f18072d : this.f18074f;
    }

    public String g() {
        return this.f18071c;
    }

    public String h() {
        return this.f18072d;
    }

    public int hashCode() {
        return new HashCodeBuilder().append(this.f18073e).append(this.f18074f).append(this.f18071c).append(this.f18072d).toHashCode();
    }

    public String i() {
        return this.f18073e;
    }

    public String j() {
        return this.f18074f;
    }

    public String toString() {
        return ReflectionToStringBuilder.toString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }

    public e a(String str) {
        this.f18071c = str;
        return this;
    }

    public void b(String str) {
        this.f18071c = str;
    }

    public e c(String str) {
        this.f18072d = str;
        return this;
    }

    public void d(String str) {
        this.f18072d = str;
    }

    public e g(String str) {
        this.f18074f = str;
        return this;
    }

    public void h(String str) {
        this.f18074f = str;
    }

    public e e(String str) {
        this.f18073e = str;
        return this;
    }

    public void f(String str) {
        this.f18073e = str;
    }
}
