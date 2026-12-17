/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package vaccino;

import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author l3gix
 */
@Remote
public interface VaccinoRemote {
    
    public List<Individuo> findAllByContrattoCovid();
    public List<Individuo> findAllByDocentiAndEtaMinore();
    public List<Individuo> findAllByPensionatiAndInteressati();
    
}
