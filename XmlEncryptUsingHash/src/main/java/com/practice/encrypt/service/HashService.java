package com.practice.encrypt.service;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.practice.encrypt.entity.DbtrRequest;
import com.practice.encrypt.entity.HashResponse;
import com.practice.encrypt.util.HashUtil;

@Service
public class HashService {

    public HashResponse processXml(String xmlData) {

        try {
            // Convert XML → Object
            XmlMapper xmlMapper = new XmlMapper();
            DbtrRequest request = xmlMapper.readValue(xmlData, DbtrRequest.class);

            // Convert to pipe string
            String data = String.join("|",
                    safe(request.getNm()),
                    safe(request.getAccNo()),
                    safe(request.getAcc_Type()),
                    safe(request.getCons_Ref_No()),
                    safe(request.getPhone()),
                    safe(request.getMobile()),
                    safe(request.getEmail()),
                    safe(request.getPan())
            );

            System.out.println("Pipe Data: " + data);

            // Generate hash
            String hash = HashUtil.generateSHA256(data);

            return new HashResponse(xmlData, hash);

        } catch (Exception e) {
            throw new RuntimeException("Error processing XML", e);
        }
    }

    private String safe(String value) {
        return value == null ? "" : value.trim();
    }
}