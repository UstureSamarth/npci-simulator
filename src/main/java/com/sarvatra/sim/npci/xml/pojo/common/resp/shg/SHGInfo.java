package com.sarvatra.sim.npci.xml.pojo.common.resp.shg;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@XmlAccessorType(XmlAccessType.FIELD)
public class SHGInfo {

    @XmlElement(name = "Detail")
    private List<SHGInfoDetail> details;

    public static SHGInfo of(List<SHGInfoDetail> details) {
        return new SHGInfo(details);
    }

}
