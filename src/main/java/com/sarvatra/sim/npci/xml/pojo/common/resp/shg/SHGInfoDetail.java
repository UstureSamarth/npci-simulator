package com.sarvatra.sim.npci.xml.pojo.common.resp.shg;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
public class SHGInfoDetail {

    @XmlAttribute(name = "id")
    private String id;

    @XmlAttribute(name = "type")
    private String type;

    @XmlAttribute(name = "custName")
    private String custName;

    @XmlAttribute(name = "authCode")
    private String authCode;

    public static SHGInfoDetail of(String id, String type, String custName) {
        return new SHGInfoDetail(id, type, custName, null);
    }
}
