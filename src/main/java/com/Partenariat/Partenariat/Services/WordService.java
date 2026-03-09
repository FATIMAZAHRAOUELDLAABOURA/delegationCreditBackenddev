package com.Partenariat.Partenariat.Services;

import com.Partenariat.Partenariat.Dtos.EtatRegionWordDTO;
import com.deepoove.poi.XWPFTemplate;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.File;

@Service
public class WordService {

    public byte[] generateWord(EtatRegionWordDTO dto) throws Exception {

        XWPFTemplate template = XWPFTemplate.compile(
                new File("src/main/resources/modele.docx")
        ).render(dto);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        template.write(out);
        template.close();

        return out.toByteArray();
    }
}

